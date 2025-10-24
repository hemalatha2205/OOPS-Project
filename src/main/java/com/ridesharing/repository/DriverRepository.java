package com.ridesharing.repository;

import com.ridesharing.model.Driver;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface DriverRepository extends JpaRepository<Driver, Long> {
    
    Optional<Driver> findByLicenseNumber(String licenseNumber);
    
    List<Driver> findByAvailableTrue();
    
    @Query("SELECT d FROM Driver d WHERE d.available = true " +
           "ORDER BY SQRT(POWER(d.latitude - :latitude, 2) + POWER(d.longitude - :longitude, 2)) ASC")
    List<Driver> findNearestAvailableDrivers(Double latitude, Double longitude);
    
    @Query("SELECT d FROM Driver d ORDER BY d.totalEarnings DESC")
    List<Driver> findTopEarningDrivers();
}
