package com.ridesharing.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class RideRequestDto {
    private Long riderId;
    private String rideType; // STANDARD, POOL, LUXURY
    private String pickupLocation;
    private Double pickupLatitude;
    private Double pickupLongitude;
    private String dropLocation;
    private Double dropLatitude;
    private Double dropLongitude;
    private Boolean surgeActive = false;
}
