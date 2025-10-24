package com.ridesharing.controller;

import com.ridesharing.model.Driver;
import com.ridesharing.model.Ride;
import com.ridesharing.model.User;
import com.ridesharing.repository.DriverRepository;
import com.ridesharing.service.DriverService;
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
@RequestMapping("/driver")
@PreAuthorize("hasRole('DRIVER')")
@RequiredArgsConstructor
public class DriverDashboardController {
    
    private final UserService userService;
    private final DriverService driverService;
    private final RideService rideService;
    private final DriverRepository driverRepository;
    
    @GetMapping("/dashboard")
    public String dashboard(Authentication authentication, Model model) {
        User user = userService.findByUsername(authentication.getName());
        Driver driver = driverRepository.findAll().stream()
                .filter(d -> d.getUser() != null && d.getUser().getId().equals(user.getId()))
                .findFirst()
                .orElse(null);
        
        model.addAttribute("user", user);
        model.addAttribute("driver", driver);
        
        if (driver != null) {
            List<Ride> assignedRides = rideService.getRidesByDriver(driver.getId());
            model.addAttribute("rides", assignedRides);
        }
        
        return "driver/dashboard";
    }
    
    @PostMapping("/toggle-status")
    @ResponseBody
    public Driver toggleOnlineStatus(Authentication authentication) {
        User user = userService.findByUsername(authentication.getName());
        Driver driver = driverRepository.findAll().stream()
                .filter(d -> d.getUser() != null && d.getUser().getId().equals(user.getId()))
                .findFirst()
                .orElseThrow(() -> new RuntimeException("Driver not found"));
        
        driver.setOnline(!driver.getOnline());
        driver.setAvailable(driver.getOnline());
        return driverRepository.save(driver);
    }
    
    @PostMapping("/update-service")
    @ResponseBody
    public Driver updateService(Authentication authentication,
                                @RequestParam String vehicleCategory,
                                @RequestParam String serviceType) {
        User user = userService.findByUsername(authentication.getName());
        Driver driver = driverRepository.findAll().stream()
                .filter(d -> d.getUser() != null && d.getUser().getId().equals(user.getId()))
                .findFirst()
                .orElseThrow(() -> new RuntimeException("Driver not found"));
        
        driver.setVehicleCategory(Driver.VehicleCategory.valueOf(vehicleCategory));
        driver.setServiceType(Driver.ServiceType.valueOf(serviceType));
        return driverRepository.save(driver);
    }
    
    @GetMapping("/my-rides")
    public String myRides(Authentication authentication, Model model) {
        User user = userService.findByUsername(authentication.getName());
        Driver driver = driverRepository.findAll().stream()
                .filter(d -> d.getUser() != null && d.getUser().getId().equals(user.getId()))
                .findFirst()
                .orElse(null);
        
        model.addAttribute("user", user);
        model.addAttribute("driver", driver);
        
        if (driver != null) {
            List<Ride> myRides = rideService.getRidesByDriver(driver.getId());
            model.addAttribute("rides", myRides);
        }
        
        return "driver/my-rides";
    }
    
    @PostMapping("/start-ride/{rideId}")
    @ResponseBody
    public Ride startRide(@PathVariable Long rideId) {
        return rideService.startRide(rideId);
    }
    
    @PostMapping("/complete-ride/{rideId}")
    @ResponseBody
    public Ride completeRide(@PathVariable Long rideId) {
        return rideService.completeRide(rideId);
    }
}
