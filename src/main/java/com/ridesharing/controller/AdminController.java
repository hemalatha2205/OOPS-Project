package com.ridesharing.controller;

import com.ridesharing.model.Driver;
import com.ridesharing.model.Ride;
import com.ridesharing.model.Rider;
import com.ridesharing.model.User;
import com.ridesharing.repository.DriverRepository;
import com.ridesharing.repository.RiderRepository;
import com.ridesharing.service.DriverService;
import com.ridesharing.service.RideService;
import com.ridesharing.service.RiderService;
import com.ridesharing.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Controller
@RequestMapping("/admin")
@PreAuthorize("hasRole('ADMIN')")
@RequiredArgsConstructor
public class AdminController {
    
    private final UserService userService;
    private final DriverService driverService;
    private final RiderService riderService;
    private final RideService rideService;
    private final DriverRepository driverRepository;
    private final RiderRepository riderRepository;
    
    @GetMapping("/dashboard")
    public String dashboard(Authentication authentication, Model model) {
        User user = userService.findByUsername(authentication.getName());
        model.addAttribute("user", user);
        
        // Get statistics
        List<User> allUsers = userService.getAllUsers();
        List<Driver> allDrivers = driverService.getAllDrivers();
        List<Rider> allRiders = riderService.getAllRiders();
        List<Ride> allRides = rideService.getAllRides();
        
        model.addAttribute("totalUsers", allUsers.size());
        model.addAttribute("totalDrivers", allDrivers.size());
        model.addAttribute("totalRiders", allRiders.size());
        model.addAttribute("totalRides", allRides.size());
        model.addAttribute("onlineDrivers", allDrivers.stream().filter(Driver::getOnline).count());
        
        return "admin/dashboard";
    }
    
    @GetMapping("/users")
    public String manageUsers(Model model) {
        model.addAttribute("users", userService.getAllUsers());
        return "admin/users";
    }
    
    @GetMapping("/drivers")
    public String manageDrivers(Model model) {
        model.addAttribute("drivers", driverService.getAllDrivers());
        return "admin/drivers";
    }
    
    @GetMapping("/customers")
    public String manageCustomers(Model model) {
        model.addAttribute("riders", riderService.getAllRiders());
        return "admin/customers";
    }
    
    @GetMapping("/rides")
    public String manageRides(Model model) {
        model.addAttribute("rides", rideService.getAllRides());
        return "admin/rides";
    }
    
    @GetMapping("/analytics")
    public String analytics(Model model) {
        Map<String, Object> analytics = rideService.getRideAnalytics();
        model.addAttribute("analytics", analytics);
        return "admin/analytics";
    }
    
    @PostMapping("/users/{id}/delete")
    @ResponseBody
    public Map<String, String> deleteUser(@PathVariable Long id) {
        userService.deleteUser(id);
        Map<String, String> response = new HashMap<>();
        response.put("status", "success");
        return response;
    }
    
    @PostMapping("/drivers/{id}/delete")
    @ResponseBody
    public Map<String, String> deleteDriver(@PathVariable Long id) {
        driverRepository.deleteById(id);
        Map<String, String> response = new HashMap<>();
        response.put("status", "success");
        return response;
    }
    
    @PostMapping("/riders/{id}/delete")
    @ResponseBody
    public Map<String, String> deleteRider(@PathVariable Long id) {
        riderRepository.deleteById(id);
        Map<String, String> response = new HashMap<>();
        response.put("status", "success");
        return response;
    }
}
