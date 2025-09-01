package com.example.meli.service;

import com.example.meli.dto.CreateProductRequest;
import com.example.meli.dto.ProductDetailResponse;
import com.example.meli.model.Product;
import java.util.List;
import java.util.UUID;

/**
 * Service interface for Product business logic.
 * This follows the Service Layer pattern to separate business logic from controllers.
 */
public interface ProductService {
    
    /**
     * Create a new product
     * @param request the product creation request
     * @return the created product
     */
    Product createProduct(CreateProductRequest request);
    
    /**
     * Get a product by ID
     * @param id the product ID
     * @return the product if found
     * @throws RuntimeException if product not found
     */
    Product getProductById(UUID id);
    
    /**
     * Get comprehensive product details for item detail page
     * @param id the product ID
     * @return comprehensive product details
     * @throws RuntimeException if product not found
     */
    ProductDetailResponse getProductDetails(UUID id);
    
    /**
     * Get all products
     * @return list of all products
     */
    List<Product> getAllProducts();
    
    /**
     * Get products by category
     * @param category the category to search for
     * @return list of products in the specified category
     */
    List<Product> getProductsByCategory(String category);
    
    /**
     * Get related products (same category, different seller)
     * @param productId the product ID to find related products for
     * @return list of related product IDs
     */
    List<UUID> getRelatedProductIds(UUID productId);
    
    /**
     * Delete a product by ID
     * @param id the product ID to delete
     * @return true if deleted, false if not found
     */
    boolean deleteProduct(UUID id);
} 