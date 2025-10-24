package com.ridesharing.service;

import com.ridesharing.model.Driver;
import com.ridesharing.repository.DriverRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
public class DriverService {
    
    private final DriverRepository driverRepository;
    
    @Transactional
    public Driver createDriver(Driver driver) {
        return driverRepository.save(driver);
    }
    
    public Driver getDriverById(Long id) {
        return driverRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Driver not found with id: " + id));
    }
    
    public List<Driver> getAllDrivers() {
        return driverRepository.findAll();
    }
    
    public List<Driver> getAvailableDrivers() {
        return driverRepository.findByAvailableTrue();
    }
    
    public List<Driver> getTopEarningDrivers() {
        return driverRepository.findTopEarningDrivers();
    }
    
    @Transactional
    public Driver updateDriverLocation(Long driverId, Double latitude, Double longitude) {
        Driver driver = getDriverById(driverId);
        driver.setLatitude(latitude);
        driver.setLongitude(longitude);
        return driverRepository.save(driver);
    }
    
    @Transactional
    public Driver updateDriverAvailability(Long driverId, Boolean available) {
        Driver driver = getDriverById(driverId);
        driver.setAvailable(available);
        return driverRepository.save(driver);
    }
}
