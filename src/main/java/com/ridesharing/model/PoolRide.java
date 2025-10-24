package com.ridesharing.model;

import jakarta.persistence.DiscriminatorValue;
import jakarta.persistence.Entity;
import lombok.*;

@Entity
@DiscriminatorValue("POOL")
@Data
@EqualsAndHashCode(callSuper = true)
@NoArgsConstructor
public class PoolRide extends Ride {
    
    private static final Double BASE_FARE = 30.0;
    private static final Double PER_KM_RATE = 8.0;
    
    @Override
    public String getRideTypeName() {
        return "Pool Ride";
    }
    
    @Override
    public Double calculateBaseFare(Double distance) {
        return BASE_FARE + (distance * PER_KM_RATE);
    }
}
