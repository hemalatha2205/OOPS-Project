package com.ridesharing.model;

import jakarta.persistence.DiscriminatorValue;
import jakarta.persistence.Entity;
import lombok.*;

@Entity
@DiscriminatorValue("LUXURY")
@Data
@EqualsAndHashCode(callSuper = true)
@NoArgsConstructor
public class LuxuryRide extends Ride {
    
    private static final Double BASE_FARE = 100.0;
    private static final Double PER_KM_RATE = 20.0;
    
    @Override
    public String getRideTypeName() {
        return "Luxury Ride";
    }
    
    @Override
    public Double calculateBaseFare(Double distance) {
        return BASE_FARE + (distance * PER_KM_RATE);
    }
}
