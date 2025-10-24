package com.ridesharing.service;

import com.ridesharing.model.Rider;
import com.ridesharing.repository.RiderRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
public class RiderService {
    
    private final RiderRepository riderRepository;
    
    @Transactional
    public Rider createRider(Rider rider) {
        return riderRepository.save(rider);
    }
    
    public Rider getRiderById(Long id) {
        return riderRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Rider not found with id: " + id));
    }
    
    public List<Rider> getAllRiders() {
        return riderRepository.findAll();
    }
    
    @Transactional
    public Rider addMoneyToWallet(Long riderId, Double amount) {
        Rider rider = getRiderById(riderId);
        rider.addToWallet(amount);
        return riderRepository.save(rider);
    }
}
