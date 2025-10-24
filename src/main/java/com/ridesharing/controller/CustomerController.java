package com.ridesharing.controller;

import com.ridesharing.model.Driver;
import com.ridesharing.model.Ride;
import com.ridesharing.model.Rider;
import com.ridesharing.model.User;
import com.ridesharing.repository.DriverRepository;
import com.ridesharing.repository.RiderRepository;
import com.ridesharing.service.RideService;
import com.ridesharing.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
@RequestMapping("/customer")
@PreAuthorize("hasRole('CUSTOMER')")
@RequiredArgsConstructor
public class CustomerController {
    
    private final UserService userService;
    private final RideService rideService;
    private final RiderRepository riderRepository;
    private final DriverRepository driverRepository;
    
    @GetMapping("/dashboard")
    public String dashboard(Authentication authentication, Model model) {
        User user = userService.findByUsername(authentication.getName());
        Rider rider = riderRepository.findAll().stream()
                .filter(r -> r.getUser() != null && r.getUser().getId().equals(user.getId()))
                .findFirst()
                .orElse(null);
        
        model.addAttribute("user", user);
        model.addAttribute("rider", rider);
        
        if (rider != null) {
            List<Ride> myRides = rideService.getRidesByRider(rider.getId());
            model.addAttribute("rides", myRides);
        }
        
        return "customer/dashboard";
    }
    
    @GetMapping("/book-ride")
    public String showBookRidePage(Authentication authentication, Model model) {
        User user = userService.findByUsername(authentication.getName());
        Rider rider = riderRepository.findAll().stream()
                .filter(r -> r.getUser() != null && r.getUser().getId().equals(user.getId()))
                .findFirst()
                .orElse(null);
        
        model.addAttribute("user", user);
        model.addAttribute("rider", rider);
        model.addAttribute("drivers", driverRepository.findByAvailableTrue());
        
        return "customer/book-ride";
    }
    
    @PostMapping("/book-ride")
    @ResponseBody
    public Ride bookRide(@RequestParam Long riderId,
                         @RequestParam String pickupLocation,
                         @RequestParam Double pickupLat,
                         @RequestParam Double pickupLng,
                         @RequestParam String dropLocation,
                         @RequestParam Double dropLat,
                         @RequestParam Double dropLng,
                         @RequestParam Double distance,
                         @RequestParam String rideType) {
        
        try {
            return rideService.requestRide(riderId, pickupLocation, pickupLat, pickupLng,
                    dropLocation, dropLat, dropLng, distance, rideType).get();
        } catch (Exception e) {
            throw new RuntimeException("Failed to book ride: " + e.getMessage(), e);
        }
    }
    
    @GetMapping("/my-rides")
    public String myRides(Authentication authentication, Model model) {
        User user = userService.findByUsername(authentication.getName());
        Rider rider = riderRepository.findAll().stream()
                .filter(r -> r.getUser() != null && r.getUser().getId().equals(user.getId()))
                .findFirst()
                .orElse(null);
        
        model.addAttribute("user", user);
        if (rider != null) {
            List<Ride> myRides = rideService.getRidesByRider(rider.getId());
            model.addAttribute("rides", myRides);
        }
        
        return "customer/my-rides";
    }
}
