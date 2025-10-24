package com.ridesharing.controller;

import com.ridesharing.model.Driver;
import com.ridesharing.service.DriverService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/drivers")
@RequiredArgsConstructor
@CrossOrigin(origins = "*")
public class DriverController {
    
    private final DriverService driverService;
    
    @PostMapping
    public ResponseEntity<Driver> createDriver(@RequestBody Driver driver) {
        return ResponseEntity.ok(driverService.createDriver(driver));
    }
    
    @GetMapping("/{id}")
    public ResponseEntity<Driver> getDriver(@PathVariable Long id) {
        return ResponseEntity.ok(driverService.getDriverById(id));
    }
    
    @GetMapping
    public ResponseEntity<List<Driver>> getAllDrivers() {
        return ResponseEntity.ok(driverService.getAllDrivers());
    }
    
    @GetMapping("/available")
    public ResponseEntity<List<Driver>> getAvailableDrivers() {
        return ResponseEntity.ok(driverService.getAvailableDrivers());
    }
    
    @GetMapping("/top-earners")
    public ResponseEntity<List<Driver>> getTopEarningDrivers() {
        return ResponseEntity.ok(driverService.getTopEarningDrivers());
    }
    
    @PutMapping("/{id}/location")
    public ResponseEntity<Driver> updateLocation(
            @PathVariable Long id,
            @RequestBody Map<String, Double> location) {
        return ResponseEntity.ok(driverService.updateDriverLocation(
                id, 
                location.get("latitude"), 
                location.get("longitude")
        ));
    }
    
    @PutMapping("/{id}/availability")
    public ResponseEntity<Driver> updateAvailability(
            @PathVariable Long id,
            @RequestBody Map<String, Boolean> availability) {
        return ResponseEntity.ok(driverService.updateDriverAvailability(
                id, 
                availability.get("available")
        ));
    }
}
