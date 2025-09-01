package com.example.meli.service;

import com.example.meli.dto.CreateSellerRequest;
import com.example.meli.model.Seller;
import com.example.meli.repository.SellerRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

/**
 * Implementation of SellerService interface.
 * This class contains the business logic for seller operations.
 */
@Service
public class SellerServiceImpl implements SellerService {
    
    private final SellerRepository sellerRepository;
    
    @Autowired
    public SellerServiceImpl(SellerRepository sellerRepository) {
        this.sellerRepository = sellerRepository;
    }
    
    @Override
    public Seller createSeller(CreateSellerRequest request) {
        // Check if username already exists
        if (sellerRepository.existsByUsername(request.getUsername())) {
            throw new RuntimeException("Username already exists: " + request.getUsername());
        }
        
        // Create a new seller from the request
        Seller seller = new Seller(
            request.getName(),
            request.getUsername(),
            request.getEmail(),
            request.getLocation(),
            request.getCity(),
            request.getCountry()
        );
        
        // Set optional fields
        if (request.getPhone() != null) {
            seller.setPhone(request.getPhone());
        }
        
        // Save and return the seller
        return sellerRepository.save(seller);
    }
    
    @Override
    public Seller getSellerById(UUID id) {
        return sellerRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Seller not found with id: " + id));
    }
    
    @Override
    public Seller getSellerByUsername(String username) {
        if (username == null || username.trim().isEmpty()) {
            throw new IllegalArgumentException("Username cannot be null or empty");
        }
        return sellerRepository.findByUsername(username.trim())
                .orElseThrow(() -> new RuntimeException("Seller not found with username: " + username));
    }
    
    @Override
    public List<Seller> getAllSellers() {
        return sellerRepository.findAll();
    }
    
    @Override
    public List<Seller> getSellersByCity(String city) {
        if (city == null || city.trim().isEmpty()) {
            throw new IllegalArgumentException("City cannot be null or empty");
        }
        return sellerRepository.findByCity(city.trim());
    }
    
    @Override
    public List<Seller> getSellersByCountry(String country) {
        if (country == null || country.trim().isEmpty()) {
            throw new IllegalArgumentException("Country cannot be null or empty");
        }
        return sellerRepository.findByCountry(country.trim());
    }
    
    @Override
    public boolean deleteSeller(UUID id) {
        if (!sellerRepository.existsById(id)) {
            return false;
        }
        return sellerRepository.deleteById(id);
    }
    
    @Override
    public void updateSellerRating(UUID sellerId, Double newRating) {
        Seller seller = getSellerById(sellerId);
        
        // Calculate new average rating
        Double currentRating = seller.getRating();
        Integer totalReviews = seller.getTotalReviews();
        
        if (totalReviews == 0) {
            seller.setRating(newRating);
        } else {
            // Simple average calculation (can be enhanced with weighted averages)
            Double newAverageRating = ((currentRating * totalReviews) + newRating) / (totalReviews + 1);
            seller.setRating(newAverageRating);
        }
        
        // Update total reviews count
        seller.setTotalReviews(totalReviews + 1);
        
        // Save the updated seller
        sellerRepository.save(seller);
    }
} 