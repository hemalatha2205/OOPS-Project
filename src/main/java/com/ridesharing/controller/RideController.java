package com.ridesharing.controller;

import com.ridesharing.dto.RideRequestDto;
import com.ridesharing.model.Ride;
import com.ridesharing.service.RideService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;
import java.util.concurrent.CompletableFuture;

@RestController
@RequestMapping("/api/rides")
@RequiredArgsConstructor
@CrossOrigin(origins = "*")
public class RideController {
    
    private final RideService rideService;
    
    @PostMapping("/request")
    public CompletableFuture<ResponseEntity<Ride>> requestRide(@RequestBody RideRequestDto request) {
        return rideService.requestRide(
                request.getRiderId(),
                request.getRideType(),
                request.getPickupLocation(),
                request.getPickupLatitude(),
                request.getPickupLongitude(),
                request.getDropLocation(),
                request.getDropLatitude(),
                request.getDropLongitude(),
                request.getSurgeActive()
        ).thenApply(ResponseEntity::ok);
    }
    
    @PutMapping("/{rideId}/start")
    public ResponseEntity<Ride> startRide(@PathVariable Long rideId) {
        return ResponseEntity.ok(rideService.startRide(rideId));
    }
    
    @PutMapping("/{rideId}/complete")
    public ResponseEntity<Ride> completeRide(@PathVariable Long rideId) {
        return ResponseEntity.ok(rideService.completeRide(rideId));
    }
    
    @GetMapping("/rider/{riderId}")
    public ResponseEntity<List<Ride>> getRidesByRider(@PathVariable Long riderId) {
        return ResponseEntity.ok(rideService.getRidesByRider(riderId));
    }
    
    @GetMapping("/driver/{driverId}")
    public ResponseEntity<List<Ride>> getRidesByDriver(@PathVariable Long driverId) {
        return ResponseEntity.ok(rideService.getRidesByDriver(driverId));
    }
    
    @GetMapping("/completed")
    public ResponseEntity<List<Ride>> getCompletedRides() {
        return ResponseEntity.ok(rideService.getCompletedRides());
    }
    
    @GetMapping("/analytics/by-type")
    public ResponseEntity<Map<String, Long>> getRidesByType() {
        return ResponseEntity.ok(rideService.getRidesByType());
    }
    
    @GetMapping("/analytics/driver-earnings")
    public ResponseEntity<Map<Long, Double>> getDriverEarnings() {
        return ResponseEntity.ok(rideService.getDriverEarnings());
    }
    
    @GetMapping("/filter")
    public ResponseEntity<List<Ride>> filterRidesByFare(
            @RequestParam Double minFare,
            @RequestParam Double maxFare) {
        return ResponseEntity.ok(rideService.filterRidesByFareRange(minFare, maxFare));
    }
}
