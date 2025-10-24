package com.ridesharing.controller;

import com.ridesharing.model.Rider;
import com.ridesharing.service.RiderService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/riders")
@RequiredArgsConstructor
@CrossOrigin(origins = "*")
public class RiderController {
    
    private final RiderService riderService;
    
    @PostMapping
    public ResponseEntity<Rider> createRider(@RequestBody Rider rider) {
        return ResponseEntity.ok(riderService.createRider(rider));
    }
    
    @GetMapping("/{id}")
    public ResponseEntity<Rider> getRider(@PathVariable Long id) {
        return ResponseEntity.ok(riderService.getRiderById(id));
    }
    
    @GetMapping
    public ResponseEntity<List<Rider>> getAllRiders() {
        return ResponseEntity.ok(riderService.getAllRiders());
    }
    
    @PostMapping("/{id}/wallet/add")
    public ResponseEntity<Rider> addMoneyToWallet(
            @PathVariable Long id,
            @RequestBody Map<String, Double> amount) {
        return ResponseEntity.ok(riderService.addMoneyToWallet(id, amount.get("amount")));
    }
}
