package com.ridesharing.repository;

import com.ridesharing.model.Ride;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface RideRepository extends JpaRepository<Ride, Long> {
    
    List<Ride> findByRiderId(Long riderId);
    
    List<Ride> findByDriverId(Long driverId);
    
    List<Ride> findByStatus(Ride.RideStatus status);
    
    @Query("SELECT r FROM Ride r WHERE r.status = 'COMPLETED'")
    List<Ride> findAllCompletedRides();
    
    @Query("SELECT r FROM Ride r WHERE r.driver.id = :driverId AND r.status = 'COMPLETED'")
    List<Ride> findCompletedRidesByDriver(Long driverId);
}
