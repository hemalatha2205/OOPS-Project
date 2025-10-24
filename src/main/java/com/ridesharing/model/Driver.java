package com.ridesharing.model;

import jakarta.persistence.*;
import lombok.*;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "drivers")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Driver {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @OneToOne
    @JoinColumn(name = "user_id", unique = true)
    private User user;
    
    @Column(nullable = false)
    private String name;
    
    @Column(nullable = false, unique = true)
    private String licenseNumber;
    
    @Column(nullable = false)
    private String vehicleType;
    
    @Column(nullable = false)
    private String vehicleNumber;
    
    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    @Builder.Default
    private VehicleCategory vehicleCategory = VehicleCategory.CAR;
    
    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    @Builder.Default
    private ServiceType serviceType = ServiceType.STANDARD;
    
    @Column(nullable = false)
    @Builder.Default
    private Boolean online = false;
    
    private Double rating;
    
    @Builder.Default
    private Boolean available = true;
    
    @Column(nullable = false)
    private Double latitude;
    
    @Column(nullable = false)
    private Double longitude;
    
    @Column(nullable = false)
    @Builder.Default
    private Double totalEarnings = 0.0;
    
    @OneToMany(mappedBy = "driver", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    @ToString.Exclude
    @Builder.Default
    private List<Ride> rideHistory = new ArrayList<>();
    
    public void addRide(Ride ride) {
        rideHistory.add(ride);
        ride.setDriver(this);
    }
    
    public void updateEarnings(Double fare) {
        this.totalEarnings += fare;
    }
    
    public enum VehicleCategory {
        CAR, AUTO, BIKE
    }
    
    public enum ServiceType {
        ECONOMY, STANDARD, PREMIUM
    }
}
