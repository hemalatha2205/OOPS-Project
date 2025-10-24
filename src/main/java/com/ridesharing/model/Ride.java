package com.ridesharing.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "rides")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Inheritance(strategy = InheritanceType.SINGLE_TABLE)
@DiscriminatorColumn(name = "ride_type", discriminatorType = DiscriminatorType.STRING)
public abstract class Ride {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "rider_id", nullable = false)
    @ToString.Exclude
    @JsonIgnoreProperties({"rideHistory", "user"})
    private Rider rider;
    
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "driver_id")
    @ToString.Exclude
    @JsonIgnoreProperties({"rideHistory", "user"})
    private Driver driver;
    
    @Column(nullable = false)
    private String pickupLocation;
    
    @Column(nullable = false)
    private String dropLocation;
    
    @Column(nullable = false)
    private Double pickupLatitude;
    
    @Column(nullable = false)
    private Double pickupLongitude;
    
    @Column(nullable = false)
    private Double dropLatitude;
    
    @Column(nullable = false)
    private Double dropLongitude;
    
    @Column(nullable = false)
    private Double distance;
    
    private Double fare;
    
    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private RideStatus status = RideStatus.REQUESTED;
    
    @Column(nullable = false)
    private LocalDateTime requestedAt = LocalDateTime.now();
    
    private LocalDateTime startedAt;
    
    private LocalDateTime completedAt;
    
    private Boolean surgeActive = false;
    
    // Abstract method to be implemented by subclasses
    public abstract String getRideTypeName();
    
    // Calculate base fare (to be used by strategy pattern)
    public abstract Double calculateBaseFare(Double distance);
    
    public enum RideStatus {
        REQUESTED, ASSIGNED, STARTED, COMPLETED, CANCELLED
    }
}
