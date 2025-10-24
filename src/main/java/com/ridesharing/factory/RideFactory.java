package com.ridesharing.factory;

import com.ridesharing.model.*;
import org.springframework.stereotype.Component;

@Component
public class RideFactory {
    
    public Ride createRide(String rideType) {
        if (rideType == null) {
            throw new IllegalArgumentException("Ride type cannot be null");
        }
        
        return switch (rideType.toUpperCase()) {
            case "STANDARD" -> new StandardRide();
            case "POOL" -> new PoolRide();
            case "LUXURY" -> new LuxuryRide();
            default -> throw new IllegalArgumentException("Invalid ride type: " + rideType);
        };
    }
}
