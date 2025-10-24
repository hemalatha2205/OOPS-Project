package com.ridesharing.strategy;

import com.ridesharing.model.Ride;

public interface FareCalculationStrategy {
    Double calculateFare(Ride ride, Double distance, Boolean surgeActive);
}
