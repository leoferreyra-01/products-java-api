package com.example.meli.repository;

import com.example.meli.model.Product;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

/**
 * Repository interface for Product operations.
 * This follows the Repository pattern to abstract data access logic.
 */
public interface ProductRepository {
    
    /**
     * Save a product to the data store
     * @param product the product to save
     * @return the saved product
     */
    Product save(Product product);
    
    /**
     * Find a product by its ID
     * @param id the product ID
     * @return Optional containing the product if found, empty otherwise
     */
    Optional<Product> findById(UUID id);
    
    /**
     * Find all products
     * @return list of all products
     */
    List<Product> findAll();
    
    /**
     * Find products by category
     * @param category the category to search for
     * @return list of products in the specified category
     */
    List<Product> findByCategory(String category);
    
    /**
     * Delete a product by ID
     * @param id the product ID to delete
     * @return true if deleted, false if not found
     */
    boolean deleteById(UUID id);
    
    /**
     * Check if a product exists by ID
     * @param id the product ID to check
     * @return true if exists, false otherwise
     */
    boolean existsById(UUID id);
} 