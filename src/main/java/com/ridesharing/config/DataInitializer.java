package com.ridesharing.config;

import com.ridesharing.model.Driver;
import com.ridesharing.model.Rider;
import com.ridesharing.repository.DriverRepository;
import com.ridesharing.repository.RiderRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.util.Arrays;

@Component
@RequiredArgsConstructor
@Slf4j
public class DataInitializer implements CommandLineRunner {
    
    private final DriverRepository driverRepository;
    private final RiderRepository riderRepository;
    
    @Override
    public void run(String... args) {
        log.info("Initializing sample data...");
        
        // Create sample drivers
        Driver driver1 = Driver.builder()
                .name("Rajesh Kumar")
                .licenseNumber("DL1234567890")
                .vehicleType("Sedan")
                .vehicleNumber("DL-01-AB-1234")
                .latitude(28.6139)
                .longitude(77.2090)
                .available(true)
                .rating(4.5)
                .totalEarnings(0.0)
                .build();
        
        Driver driver2 = Driver.builder()
                .name("Amit Sharma")
                .licenseNumber("DL0987654321")
                .vehicleType("SUV")
                .vehicleNumber("DL-02-CD-5678")
                .latitude(28.6200)
                .longitude(77.2100)
                .available(true)
                .rating(4.7)
                .totalEarnings(0.0)
                .build();
        
        Driver driver3 = Driver.builder()
                .name("Priya Singh")
                .licenseNumber("DL1122334455")
                .vehicleType("Hatchback")
                .vehicleNumber("DL-03-EF-9012")
                .latitude(28.6250)
                .longitude(77.2150)
                .available(true)
                .rating(4.8)
                .totalEarnings(0.0)
                .build();
        
        driverRepository.saveAll(Arrays.asList(driver1, driver2, driver3));
        
        // Create sample riders
        Rider rider1 = Rider.builder()
                .name("Vikram Patel")
                .email("vikram@example.com")
                .phoneNumber("+91-9876543210")
                .walletBalance(1000.0)
                .rating(4.6)
                .build();
        
        Rider rider2 = Rider.builder()
                .name("Neha Gupta")
                .email("neha@example.com")
                .phoneNumber("+91-9876543211")
                .walletBalance(1500.0)
                .rating(4.7)
                .build();
        
        Rider rider3 = Rider.builder()
                .name("Arjun Reddy")
                .email("arjun@example.com")
                .phoneNumber("+91-9876543212")
                .walletBalance(800.0)
                .rating(4.5)
                .build();
        
        riderRepository.saveAll(Arrays.asList(rider1, rider2, rider3));
        
        log.info("Sample data initialized successfully!");
        log.info("Created {} drivers and {} riders", 3, 3);
    }
}
