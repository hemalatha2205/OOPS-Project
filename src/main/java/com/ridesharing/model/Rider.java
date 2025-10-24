package com.ridesharing.model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.*;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "riders")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Rider {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @OneToOne
    @JoinColumn(name = "user_id", unique = true)
    private User user;
    
    @Column(nullable = false)
    private String name;
    
    @Column(nullable = false, unique = true)
    private String email;
    
    @Column(nullable = false)
    private String phoneNumber;
    
    private Double rating;
    
    @Column(nullable = false)
    @Builder.Default
    private Double walletBalance = 0.0;
    
    @OneToMany(mappedBy = "rider", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    @ToString.Exclude
    @JsonIgnore
    @Builder.Default
    private List<Ride> rideHistory = new ArrayList<>();
    
    public void addRide(Ride ride) {
        rideHistory.add(ride);
        ride.setRider(this);
    }
    
    public void deductFromWallet(Double amount) {
        if (this.walletBalance >= amount) {
            this.walletBalance -= amount;
        } else {
            throw new IllegalStateException("Insufficient wallet balance");
        }
    }
    
    public void addToWallet(Double amount) {
        this.walletBalance += amount;
    }
}
