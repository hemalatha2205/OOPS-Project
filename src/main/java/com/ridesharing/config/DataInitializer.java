package com.ridesharing.config;

import com.ridesharing.model.Driver;
import com.ridesharing.model.Rider;
import com.ridesharing.model.User;
import com.ridesharing.repository.DriverRepository;
import com.ridesharing.repository.RiderRepository;
import com.ridesharing.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

import java.util.Arrays;

@Component
@RequiredArgsConstructor
@Slf4j
public class DataInitializer implements CommandLineRunner {
    
    private final DriverRepository driverRepository;
    private final RiderRepository riderRepository;
    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    
    @Override
    public void run(String... args) {
        log.info("Initializing sample data...");
        
        // Create admin user
        User adminUser = User.builder()
                .username("admin")
                .password(passwordEncoder.encode("admin123"))
                .name("System Admin")
                .email("admin@rideshare.com")
                .phoneNumber("+91-1234567890")
                .role(User.UserRole.ADMIN)
                .enabled(true)
                .build();
        userRepository.save(adminUser);
        
        // Create driver users and drivers
        User driverUser1 = User.builder()
                .username("driver1")
                .password(passwordEncoder.encode("driver123"))
                .name("Rajesh Kumar")
                .email("rajesh@rideshare.com")
                .phoneNumber("+91-9876543210")
                .role(User.UserRole.DRIVER)
                .enabled(true)
                .build();
        userRepository.save(driverUser1);
        
        Driver driver1 = Driver.builder()
                .user(driverUser1)
                .name("Rajesh Kumar")
                .licenseNumber("DL1234567890")
                .vehicleType("Sedan")
                .vehicleNumber("DL-01-AB-1234")
                .vehicleCategory(Driver.VehicleCategory.CAR)
                .serviceType(Driver.ServiceType.STANDARD)
                .latitude(28.6139)
                .longitude(77.2090)
                .available(true)
                .online(false)
                .rating(4.5)
                .totalEarnings(0.0)
                .build();
        
        User driverUser2 = User.builder()
                .username("driver2")
                .password(passwordEncoder.encode("driver123"))
                .name("Amit Sharma")
                .email("amit@rideshare.com")
                .phoneNumber("+91-9876543211")
                .role(User.UserRole.DRIVER)
                .enabled(true)
                .build();
        userRepository.save(driverUser2);
        
        Driver driver2 = Driver.builder()
                .user(driverUser2)
                .name("Amit Sharma")
                .licenseNumber("DL0987654321")
                .vehicleType("SUV")
                .vehicleNumber("DL-02-CD-5678")
                .vehicleCategory(Driver.VehicleCategory.AUTO)
                .serviceType(Driver.ServiceType.ECONOMY)
                .latitude(28.6200)
                .longitude(77.2100)
                .available(true)
                .online(false)
                .rating(4.7)
                .totalEarnings(0.0)
                .build();
        
        User driverUser3 = User.builder()
                .username("driver3")
                .password(passwordEncoder.encode("driver123"))
                .name("Priya Singh")
                .email("priya@rideshare.com")
                .phoneNumber("+91-9876543212")
                .role(User.UserRole.DRIVER)
                .enabled(true)
                .build();
        userRepository.save(driverUser3);
        
        Driver driver3 = Driver.builder()
                .user(driverUser3)
                .name("Priya Singh")
                .licenseNumber("DL1122334455")
                .vehicleType("Hatchback")
                .vehicleNumber("DL-03-EF-9012")
                .vehicleCategory(Driver.VehicleCategory.BIKE)
                .serviceType(Driver.ServiceType.PREMIUM)
                .latitude(28.6250)
                .longitude(77.2150)
                .available(true)
                .online(false)
                .rating(4.8)
                .totalEarnings(0.0)
                .build();
        
        driverRepository.saveAll(Arrays.asList(driver1, driver2, driver3));
        
        // Create customer users and riders
        User customerUser1 = User.builder()
                .username("customer1")
                .password(passwordEncoder.encode("customer123"))
                .name("Vikram Patel")
                .email("vikram@rideshare.com")
                .phoneNumber("+91-9876543213")
                .role(User.UserRole.CUSTOMER)
                .enabled(true)
                .build();
        userRepository.save(customerUser1);
        
        Rider rider1 = Rider.builder()
                .user(customerUser1)
                .name("Vikram Patel")
                .email("vikram@rideshare.com")
                .phoneNumber("+91-9876543213")
                .walletBalance(1000.0)
                .rating(4.6)
                .build();
        
        User customerUser2 = User.builder()
                .username("customer2")
                .password(passwordEncoder.encode("customer123"))
                .name("Neha Gupta")
                .email("neha@rideshare.com")
                .phoneNumber("+91-9876543214")
                .role(User.UserRole.CUSTOMER)
                .enabled(true)
                .build();
        userRepository.save(customerUser2);
        
        Rider rider2 = Rider.builder()
                .user(customerUser2)
                .name("Neha Gupta")
                .email("neha@rideshare.com")
                .phoneNumber("+91-9876543214")
                .walletBalance(1500.0)
                .rating(4.7)
                .build();
        
        User customerUser3 = User.builder()
                .username("customer3")
                .password(passwordEncoder.encode("customer123"))
                .name("Arjun Reddy")
                .email("arjun@rideshare.com")
                .phoneNumber("+91-9876543215")
                .role(User.UserRole.CUSTOMER)
                .enabled(true)
                .build();
        userRepository.save(customerUser3);
        
        Rider rider3 = Rider.builder()
                .user(customerUser3)
                .name("Arjun Reddy")
                .email("arjun@rideshare.com")
                .phoneNumber("+91-9876543215")
                .walletBalance(800.0)
                .rating(4.5)
                .build();
        
        riderRepository.saveAll(Arrays.asList(rider1, rider2, rider3));
        
        log.info("Sample data initialized successfully!");
        log.info("Created 1 admin, 3 drivers, and 3 customers");
    }
}
