package com.ridesharing.controller;

import com.ridesharing.service.DriverService;
import com.ridesharing.service.RiderService;
import com.ridesharing.service.RideService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@Controller
@RequiredArgsConstructor
public class WebController {
    
    private final RiderService riderService;
    private final DriverService driverService;
    private final RideService rideService;
    
    @GetMapping("/")
    public String index() {
        return "redirect:/riders";
    }
    
    @GetMapping("/riders")
    public String riders(Model model) {
        model.addAttribute("riders", riderService.getAllRiders());
        return "riders";
    }
    
    @GetMapping("/drivers")
    public String drivers(Model model) {
        model.addAttribute("drivers", driverService.getAllDrivers());
        return "drivers";
    }
    
    @GetMapping("/book-ride")
    public String bookRide(Model model) {
        model.addAttribute("riders", riderService.getAllRiders());
        return "book-ride";
    }
    
    @GetMapping("/rides")
    public String rides(Model model) {
        model.addAttribute("ridesByType", rideService.getRidesByType());
        return "rides";
    }
    
    @GetMapping("/analytics")
    public String analytics(Model model) {
        model.addAttribute("topDrivers", driverService.getTopEarningDrivers());
        model.addAttribute("ridesByType", rideService.getRidesByType());
        model.addAttribute("completedRides", rideService.getCompletedRides().size());
        return "analytics";
    }
}
