package com.ridesharing.service;

import com.ridesharing.exception.NoDriverAvailableException;
import com.ridesharing.factory.RideFactory;
import com.ridesharing.model.*;
import com.ridesharing.repository.DriverRepository;
import com.ridesharing.repository.RideRepository;
import com.ridesharing.repository.RiderRepository;
import com.ridesharing.strategy.FareCalculationStrategy;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CompletableFuture;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
@Slf4j
public class RideService {
    
    private final RideRepository rideRepository;
    private final DriverRepository driverRepository;
    private final RiderRepository riderRepository;
    private final RideFactory rideFactory;
    private final FareCalculationStrategy fareCalculationStrategy;
    
    // Overloaded method for customer controller
    @Transactional
    @Async
    public synchronized CompletableFuture<Ride> requestRide(Long riderId, 
                                                              String pickupLocation, Double pickupLat, Double pickupLon,
                                                              String dropLocation, Double dropLat, Double dropLon,
                                                              Double distance, String rideType) {
        return requestRide(riderId, rideType, pickupLocation, pickupLat, pickupLon, 
                          dropLocation, dropLat, dropLon, false);
    }
    
    @Transactional
    @Async
    public synchronized CompletableFuture<Ride> requestRide(Long riderId, String rideType, 
                                                              String pickupLocation, Double pickupLat, Double pickupLon,
                                                              String dropLocation, Double dropLat, Double dropLon,
                                                              Boolean surgeActive) {
        log.info("Processing ride request for rider: {}, type: {}", riderId, rideType);
        
        // Find rider
        Rider rider = riderRepository.findById(riderId)
                .orElseThrow(() -> new IllegalArgumentException("Rider not found with id: " + riderId));
        
        // Create ride using factory
        Ride ride = rideFactory.createRide(rideType);
        ride.setRider(rider);
        ride.setPickupLocation(pickupLocation);
        ride.setPickupLatitude(pickupLat);
        ride.setPickupLongitude(pickupLon);
        ride.setDropLocation(dropLocation);
        ride.setDropLatitude(dropLat);
        ride.setDropLongitude(dropLon);
        
        // Calculate distance (simple Euclidean for demo)
        Double distance = calculateDistance(pickupLat, pickupLon, dropLat, dropLon);
        ride.setDistance(distance);
        
        // Calculate fare using strategy
        Double fare = fareCalculationStrategy.calculateFare(ride, distance, surgeActive);
        ride.setFare(fare);
        ride.setSurgeActive(surgeActive);
        
        // Assign driver
        Driver driver = findNearestAvailableDriver(pickupLat, pickupLon);
        if (driver == null) {
            ride.setStatus(Ride.RideStatus.CANCELLED);
            rideRepository.save(ride);
            throw new NoDriverAvailableException("No drivers available in your area");
        }
        
        ride.setDriver(driver);
        ride.setStatus(Ride.RideStatus.ASSIGNED);
        
        // Update driver availability
        driver.setAvailable(false);
        driverRepository.save(driver);
        
        // Save ride
        Ride savedRide = rideRepository.save(ride);
        
        log.info("Ride {} assigned to driver {}", savedRide.getId(), driver.getId());
        
        return CompletableFuture.completedFuture(savedRide);
    }
    
    @Transactional
    public Ride startRide(Long rideId) {
        Ride ride = rideRepository.findById(rideId)
                .orElseThrow(() -> new IllegalArgumentException("Ride not found"));
        
        if (ride.getStatus() != Ride.RideStatus.ASSIGNED) {
            throw new IllegalStateException("Ride cannot be started. Current status: " + ride.getStatus());
        }
        
        ride.setStatus(Ride.RideStatus.STARTED);
        ride.setStartedAt(LocalDateTime.now());
        
        return rideRepository.save(ride);
    }
    
    @Transactional
    public Ride completeRide(Long rideId) {
        Ride ride = rideRepository.findById(rideId)
                .orElseThrow(() -> new IllegalArgumentException("Ride not found"));
        
        if (ride.getStatus() != Ride.RideStatus.STARTED) {
            throw new IllegalStateException("Ride cannot be completed. Current status: " + ride.getStatus());
        }
        
        ride.setStatus(Ride.RideStatus.COMPLETED);
        ride.setCompletedAt(LocalDateTime.now());
        
        // Update driver earnings and availability
        Driver driver = ride.getDriver();
        driver.updateEarnings(ride.getFare());
        driver.setAvailable(true);
        driverRepository.save(driver);
        
        // Deduct from rider wallet
        Rider rider = ride.getRider();
        rider.deductFromWallet(ride.getFare());
        riderRepository.save(rider);
        
        return rideRepository.save(ride);
    }
    
    public List<Ride> getRidesByRider(Long riderId) {
        return rideRepository.findByRiderId(riderId);
    }
    
    public List<Ride> getRidesByDriver(Long driverId) {
        return rideRepository.findByDriverId(driverId);
    }
    
    public List<Ride> getCompletedRides() {
        return rideRepository.findAllCompletedRides();
    }
    
    public Map<String, Long> getRidesByType() {
        return rideRepository.findAll().stream()
                .collect(Collectors.groupingBy(Ride::getRideTypeName, Collectors.counting()));
    }
    
    public Map<Long, Double> getDriverEarnings() {
        return rideRepository.findAllCompletedRides().stream()
                .collect(Collectors.groupingBy(
                        ride -> ride.getDriver().getId(),
                        Collectors.summingDouble(Ride::getFare)
                ));
    }
    
    public List<Ride> filterRidesByFareRange(Double minFare, Double maxFare) {
        return rideRepository.findAll().stream()
                .filter(ride -> ride.getFare() >= minFare && ride.getFare() <= maxFare)
                .collect(Collectors.toList());
    }
    
    public List<Ride> getAllRides() {
        return rideRepository.findAll();
    }
    
    public Map<String, Object> getRideAnalytics() {
        List<Ride> allRides = rideRepository.findAll();
        List<Ride> completedRides = rideRepository.findAllCompletedRides();
        
        Double totalRevenue = completedRides.stream()
                .mapToDouble(Ride::getFare)
                .sum();
        
        Double averageFare = completedRides.isEmpty() ? 0.0 : 
                completedRides.stream().mapToDouble(Ride::getFare).average().orElse(0.0);
        
        return Map.of(
                "totalRides", allRides.size(),
                "completedRides", completedRides.size(),
                "totalRevenue", Math.round(totalRevenue * 100.0) / 100.0,
                "averageFare", Math.round(averageFare * 100.0) / 100.0
        );
    }
    
    private Driver findNearestAvailableDriver(Double latitude, Double longitude) {
        List<Driver> drivers = driverRepository.findNearestAvailableDrivers(latitude, longitude);
        return drivers.isEmpty() ? null : drivers.get(0);
    }
    
    private Double calculateDistance(Double lat1, Double lon1, Double lat2, Double lon2) {
        // Haversine formula for better accuracy
        final int R = 6371; // Radius of the earth in km
        
        Double latDistance = Math.toRadians(lat2 - lat1);
        Double lonDistance = Math.toRadians(lon2 - lon1);
        Double a = Math.sin(latDistance / 2) * Math.sin(latDistance / 2)
                + Math.cos(Math.toRadians(lat1)) * Math.cos(Math.toRadians(lat2))
                * Math.sin(lonDistance / 2) * Math.sin(lonDistance / 2);
        Double c = 2 * Math.atan2(Math.sqrt(a), Math.sqrt(1 - a));
        Double distance = R * c;
        
        return Math.round(distance * 100.0) / 100.0;
    }
}
