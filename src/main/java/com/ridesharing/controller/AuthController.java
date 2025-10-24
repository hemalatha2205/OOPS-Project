package com.ridesharing.controller;

import com.ridesharing.model.Driver;
import com.ridesharing.model.Rider;
import com.ridesharing.model.User;
import com.ridesharing.service.DriverService;
import com.ridesharing.service.RiderService;
import com.ridesharing.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequiredArgsConstructor
public class AuthController {
    
    private final UserService userService;
    private final DriverService driverService;
    private final RiderService riderService;
    
    @GetMapping("/")
    public String index() {
        return "redirect:/login";
    }
    
    @GetMapping("/login")
    public String login() {
        return "login";
    }
    
    @GetMapping("/register")
    public String showRegistrationForm(Model model) {
        return "register";
    }
    
    @PostMapping("/register")
    public String registerUser(
            @RequestParam String username,
            @RequestParam String password,
            @RequestParam String name,
            @RequestParam String email,
            @RequestParam String phoneNumber,
            @RequestParam String role,
            // Driver-specific fields (optional)
            @RequestParam(required = false) String licenseNumber,
            @RequestParam(required = false) String vehicleNumber,
            @RequestParam(required = false) String vehicleType,
            @RequestParam(required = false) String vehicleCategory,
            @RequestParam(required = false) String serviceType,
            RedirectAttributes redirectAttributes) {
        try {
            // Create User entity
            User user = new User();
            user.setUsername(username);
            user.setPassword(password);
            user.setName(name);
            user.setEmail(email);
            user.setPhoneNumber(phoneNumber);
            user.setEnabled(true);
            
            // Set role based on selection
            if ("DRIVER".equals(role)) {
                user.setRole(User.UserRole.DRIVER);
            } else if ("CUSTOMER".equals(role)) {
                user.setRole(User.UserRole.CUSTOMER);
            } else {
                throw new IllegalArgumentException("Invalid role selected");
            }
            
            // Register user
            User savedUser = userService.registerUser(user);
            
            // Create Driver or Rider entity based on role
            if ("DRIVER".equals(role)) {
                Driver driver = Driver.builder()
                        .user(savedUser)
                        .name(name)
                        .licenseNumber(licenseNumber)
                        .vehicleType(vehicleType)
                        .vehicleNumber(vehicleNumber)
                        .vehicleCategory(Driver.VehicleCategory.valueOf(vehicleCategory))
                        .serviceType(Driver.ServiceType.valueOf(serviceType))
                        .online(false)
                        .available(true)
                        .latitude(12.9716) // Default location (Bangalore)
                        .longitude(77.5946)
                        .totalEarnings(0.0)
                        .build();
                
                driverService.createDriver(driver);
            } else {
                Rider rider = Rider.builder()
                        .user(savedUser)
                        .name(name)
                        .email(email)
                        .phoneNumber(phoneNumber)
                        .walletBalance(100.0) // Initial bonus
                        .build();
                
                riderService.createRider(rider);
            }
            
            redirectAttributes.addFlashAttribute("success", 
                "Registration successful! You can now login as a " + role.toLowerCase() + ".");
            return "redirect:/login";
            
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("error", e.getMessage());
            return "redirect:/register";
        }
    }
    
    @GetMapping("/dashboard")
    public String dashboard(Authentication authentication) {
        if (authentication == null) {
            return "redirect:/login";
        }
        
        if (authentication.getAuthorities().contains(new SimpleGrantedAuthority("ROLE_ADMIN"))) {
            return "redirect:/admin/dashboard";
        } else if (authentication.getAuthorities().contains(new SimpleGrantedAuthority("ROLE_DRIVER"))) {
            return "redirect:/driver/dashboard";
        } else if (authentication.getAuthorities().contains(new SimpleGrantedAuthority("ROLE_CUSTOMER"))) {
            return "redirect:/customer/dashboard";
        }
        
        return "redirect:/login";
    }
}
