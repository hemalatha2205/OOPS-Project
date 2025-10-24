package com.ridesharing.model;

import jakarta.persistence.DiscriminatorValue;
import jakarta.persistence.Entity;
import lombok.*;

@Entity
@DiscriminatorValue("STANDARD")
@Data
@EqualsAndHashCode(callSuper = true)
@NoArgsConstructor
public class StandardRide extends Ride {
    
    private static final Double BASE_FARE = 50.0;
    private static final Double PER_KM_RATE = 12.0;
    
    @Override
    public String getRideTypeName() {
        return "Standard Ride";
    }
    
    @Override
    public Double calculateBaseFare(Double distance) {
        return BASE_FARE + (distance * PER_KM_RATE);
    }
}
