package com.ridesharing.factory;

import com.ridesharing.model.LuxuryRide;
import com.ridesharing.model.PoolRide;
import com.ridesharing.model.Ride;
import com.ridesharing.model.StandardRide;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class RideFactoryTest {
    
    private final RideFactory rideFactory = new RideFactory();
    
    @Test
    void testCreateStandardRide() {
        Ride ride = rideFactory.createRide("STANDARD");
        assertInstanceOf(StandardRide.class, ride);
        assertEquals("Standard Ride", ride.getRideTypeName());
    }
    
    @Test
    void testCreatePoolRide() {
        Ride ride = rideFactory.createRide("POOL");
        assertInstanceOf(PoolRide.class, ride);
        assertEquals("Pool Ride", ride.getRideTypeName());
    }
    
    @Test
    void testCreateLuxuryRide() {
        Ride ride = rideFactory.createRide("LUXURY");
        assertInstanceOf(LuxuryRide.class, ride);
        assertEquals("Luxury Ride", ride.getRideTypeName());
    }
    
    @Test
    void testCreateRideWithInvalidType() {
        assertThrows(IllegalArgumentException.class, () -> {
            rideFactory.createRide("INVALID");
        });
    }
    
    @Test
    void testCreateRideWithNullType() {
        assertThrows(IllegalArgumentException.class, () -> {
            rideFactory.createRide(null);
        });
    }
}
