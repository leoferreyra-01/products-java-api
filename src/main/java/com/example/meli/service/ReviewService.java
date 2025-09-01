package com.example.meli.service;

import com.example.meli.dto.CreateReviewRequest;
import com.example.meli.model.Review;
import java.util.List;
import java.util.UUID;

/**
 * Service interface for Review business logic.
 */
public interface ReviewService {
    
    /**
     * Create a new review
     * @param request the review creation request
     * @return the created review
     */
    Review createReview(CreateReviewRequest request);
    
    /**
     * Get a review by ID
     * @param id the review ID
     * @return the review if found
     * @throws RuntimeException if review not found
     */
    Review getReviewById(UUID id);
    
    /**
     * Get all reviews for a specific product
     * @param productId the product ID
     * @return list of reviews for the product
     */
    List<Review> getReviewsByProductId(UUID productId);
    
    /**
     * Get all reviews for a specific seller
     * @param sellerId the seller ID
     * @return list of reviews for the seller
     */
    List<Review> getReviewsBySellerId(UUID sellerId);
    
    /**
     * Get recent reviews for a product (limited count)
     * @param productId the product ID
     * @param limit the maximum number of reviews to return
     * @return list of recent reviews
     */
    List<Review> getRecentReviewsByProductId(UUID productId, int limit);
    
    /**
     * Get all reviews
     * @return list of all reviews
     */
    List<Review> getAllReviews();
    
    /**
     * Get reviews by rating
     * @param rating the rating to search for
     * @return list of reviews with the specified rating
     */
    List<Review> getReviewsByRating(Integer rating);
    
    /**
     * Get reviews by verified purchase status
     * @param isVerifiedPurchase the verification status
     * @return list of reviews with the specified verification status
     */
    List<Review> getReviewsByVerifiedPurchase(Boolean isVerifiedPurchase);
    
    /**
     * Delete a review by ID
     * @param id the review ID to delete
     * @return true if deleted, false if not found
     */
    boolean deleteReview(UUID id);
    
    /**
     * Calculate average rating for a product
     * @param productId the product ID
     * @return the average rating
     */
    Double calculateAverageRatingForProduct(UUID productId);
    
    /**
     * Calculate average rating for a seller
     * @param sellerId the seller ID
     * @return the average rating
     */
    Double calculateAverageRatingForSeller(UUID sellerId);
} 