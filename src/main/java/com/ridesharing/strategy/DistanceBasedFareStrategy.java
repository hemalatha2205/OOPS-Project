package com.ridesharing.strategy;

import com.ridesharing.model.Ride;
import org.springframework.stereotype.Component;

@Component
public class DistanceBasedFareStrategy implements FareCalculationStrategy {
    
    private static final Double SURGE_MULTIPLIER = 1.5;
    
    @Override
    public Double calculateFare(Ride ride, Double distance, Boolean surgeActive) {
        // Get base fare from the ride type
        Double baseFare = ride.calculateBaseFare(distance);
        
        // Apply surge pricing if active
        if (surgeActive != null && surgeActive) {
            baseFare *= SURGE_MULTIPLIER;
        }
        
        // Round to 2 decimal places
        return Math.round(baseFare * 100.0) / 100.0;
    }
}
