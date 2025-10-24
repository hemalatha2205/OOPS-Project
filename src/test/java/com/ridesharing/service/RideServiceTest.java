package com.ridesharing.service;

import com.ridesharing.factory.RideFactory;
import com.ridesharing.model.*;
import com.ridesharing.repository.DriverRepository;
import com.ridesharing.repository.RideRepository;
import com.ridesharing.repository.RiderRepository;
import com.ridesharing.strategy.DistanceBasedFareStrategy;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Arrays;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class RideServiceTest {
    
    @Mock
    private RideRepository rideRepository;
    
    @Mock
    private DriverRepository driverRepository;
    
    @Mock
    private RiderRepository riderRepository;
    
    @Mock
    private RideFactory rideFactory;
    
    @Mock
    private DistanceBasedFareStrategy fareCalculationStrategy;
    
    @InjectMocks
    private RideService rideService;
    
    private Rider testRider;
    private Driver testDriver;
    
    @BeforeEach
    void setUp() {
        testRider = Rider.builder()
                .id(1L)
                .name("Test Rider")
                .email("test@example.com")
                .phoneNumber("+91-1234567890")
                .walletBalance(1000.0)
                .build();
        
        testDriver = Driver.builder()
                .id(1L)
                .name("Test Driver")
                .licenseNumber("TEST123")
                .vehicleType("Sedan")
                .vehicleNumber("TEST-001")
                .latitude(28.6139)
                .longitude(77.2090)
                .available(true)
                .totalEarnings(0.0)
                .build();
    }
    
    @Test
    void testStandardRideFareCalculation() {
        // Given
        StandardRide ride = new StandardRide();
        Double distance = 10.0;
        
        // When
        Double fare = ride.calculateBaseFare(distance);
        
        // Then
        assertEquals(170.0, fare); // 50 + (10 * 12)
    }
    
    @Test
    void testPoolRideFareCalculation() {
        // Given
        PoolRide ride = new PoolRide();
        Double distance = 10.0;
        
        // When
        Double fare = ride.calculateBaseFare(distance);
        
        // Then
        assertEquals(110.0, fare); // 30 + (10 * 8)
    }
    
    @Test
    void testLuxuryRideFareCalculation() {
        // Given
        LuxuryRide ride = new LuxuryRide();
        Double distance = 10.0;
        
        // When
        Double fare = ride.calculateBaseFare(distance);
        
        // Then
        assertEquals(300.0, fare); // 100 + (10 * 20)
    }
    
    @Test
    void testSurgePricingCalculation() {
        // Given
        StandardRide ride = new StandardRide();
        Double distance = 10.0;
        Double baseFare = ride.calculateBaseFare(distance);
        
        // When - Apply 1.5x surge
        Double surgedFare = baseFare * 1.5;
        
        // Then
        assertEquals(255.0, surgedFare); // 170 * 1.5
    }
    
    @Test
    void testCompleteRide() {
        // Given
        Ride ride = new StandardRide();
        ride.setId(1L);
        ride.setStatus(Ride.RideStatus.STARTED);
        ride.setFare(200.0);
        ride.setRider(testRider);
        ride.setDriver(testDriver);
        
        when(rideRepository.findById(1L)).thenReturn(Optional.of(ride));
        when(rideRepository.save(any(Ride.class))).thenReturn(ride);
        when(driverRepository.save(any(Driver.class))).thenReturn(testDriver);
        when(riderRepository.save(any(Rider.class))).thenReturn(testRider);
        
        // When
        Ride completedRide = rideService.completeRide(1L);
        
        // Then
        assertEquals(Ride.RideStatus.COMPLETED, completedRide.getStatus());
        assertEquals(800.0, testRider.getWalletBalance()); // 1000 - 200
        assertEquals(200.0, testDriver.getTotalEarnings());
        assertTrue(testDriver.getAvailable());
        
        verify(rideRepository).save(ride);
        verify(driverRepository).save(testDriver);
        verify(riderRepository).save(testRider);
    }
}
