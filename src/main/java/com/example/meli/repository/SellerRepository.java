package com.example.meli.repository;

import com.example.meli.model.Seller;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

/**
 * Repository interface for Seller operations.
 */
public interface SellerRepository {
    
    /**
     * Save a seller to the data store
     * @param seller the seller to save
     * @return the saved seller
     */
    Seller save(Seller seller);
    
    /**
     * Find a seller by its ID
     * @param id the seller ID
     * @return Optional containing the seller if found, empty otherwise
     */
    Optional<Seller> findById(UUID id);
    
    /**
     * Find a seller by username
     * @param username the username to search for
     * @return Optional containing the seller if found, empty otherwise
     */
    Optional<Seller> findByUsername(String username);
    
    /**
     * Find all sellers
     * @return list of all sellers
     */
    List<Seller> findAll();
    
    /**
     * Find sellers by city
     * @param city the city to search for
     * @return list of sellers in the specified city
     */
    List<Seller> findByCity(String city);
    
    /**
     * Find sellers by country
     * @param country the country to search for
     * @return list of sellers in the specified country
     */
    List<Seller> findByCountry(String country);
    
    /**
     * Delete a seller by ID
     * @param id the seller ID to delete
     * @return true if deleted, false if not found
     */
    boolean deleteById(UUID id);
    
    /**
     * Check if a seller exists by ID
     * @param id the seller ID to check
     * @return true if exists, false otherwise
     */
    boolean existsById(UUID id);
    
    /**
     * Check if a seller exists by username
     * @param username the username to check
     * @return true if exists, false otherwise
     */
    boolean existsByUsername(String username);
} 