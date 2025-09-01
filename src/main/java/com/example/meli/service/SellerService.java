package com.example.meli.service;

import com.example.meli.dto.CreateSellerRequest;
import com.example.meli.model.Seller;
import java.util.List;
import java.util.UUID;

/**
 * Service interface for Seller business logic.
 */
public interface SellerService {
    
    /**
     * Create a new seller
     * @param request the seller creation request
     * @return the created seller
     */
    Seller createSeller(CreateSellerRequest request);
    
    /**
     * Get a seller by ID
     * @param id the seller ID
     * @return the seller if found
     * @throws RuntimeException if seller not found
     */
    Seller getSellerById(UUID id);
    
    /**
     * Get a seller by username
     * @param username the username
     * @return the seller if found
     * @throws RuntimeException if seller not found
     */
    Seller getSellerByUsername(String username);
    
    /**
     * Get all sellers
     * @return list of all sellers
     */
    List<Seller> getAllSellers();
    
    /**
     * Get sellers by city
     * @param city the city to search for
     * @return list of sellers in the specified city
     */
    List<Seller> getSellersByCity(String city);
    
    /**
     * Get sellers by country
     * @param country the country to search for
     * @return list of sellers in the specified country
     */
    List<Seller> getSellersByCountry(String country);
    
    /**
     * Delete a seller by ID
     * @param id the seller ID to delete
     * @return true if deleted, false if not found
     */
    boolean deleteSeller(UUID id);
    
    /**
     * Update seller rating based on new reviews
     * @param sellerId the seller ID
     * @param newRating the new rating to incorporate
     */
    void updateSellerRating(UUID sellerId, Double newRating);
} 