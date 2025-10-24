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
    
    @Query(value = "SELECT * FROM drivers d WHERE d.available = true " +
           "ORDER BY ((d.latitude - ?1) * (d.latitude - ?1) + " +
           "(d.longitude - ?2) * (d.longitude - ?2))", 
           nativeQuery = true)
    List<Driver> findNearestAvailableDrivers(Double latitude, Double longitude);
    
    @Query("SELECT d FROM Driver d ORDER BY d.totalEarnings DESC")
    List<Driver> findTopEarningDrivers();
}
