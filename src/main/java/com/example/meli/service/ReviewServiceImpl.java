package com.example.meli.service;

import com.example.meli.dto.CreateReviewRequest;
import com.example.meli.model.Review;
import com.example.meli.repository.ReviewRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

/**
 * Implementation of ReviewService interface.
 * This class contains the business logic for review operations.
 */
@Service
public class ReviewServiceImpl implements ReviewService {
    
    private final ReviewRepository reviewRepository;
    
    @Autowired
    public ReviewServiceImpl(ReviewRepository reviewRepository) {
        this.reviewRepository = reviewRepository;
    }
    
    @Override
    public Review createReview(CreateReviewRequest request) {
        // Create a new review from the request
        Review review = new Review(
            request.getProductId(),
            request.getSellerId(),
            request.getReviewerName(),
            request.getReviewerUsername(),
            request.getRating(),
            request.getTitle(),
            request.getComment()
        );
        
        // Set optional fields
        if (request.getReviewType() != null) {
            review.setReviewType(request.getReviewType());
        }
        if (request.getIsVerifiedPurchase() != null) {
            review.setIsVerifiedPurchase(request.getIsVerifiedPurchase());
        }
        
        // Save and return the review
        return reviewRepository.save(review);
    }
    
    @Override
    public Review getReviewById(UUID id) {
        return reviewRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Review not found with id: " + id));
    }
    
    @Override
    public List<Review> getReviewsByProductId(UUID productId) {
        if (productId == null) {
            throw new IllegalArgumentException("Product ID cannot be null");
        }
        return reviewRepository.findByProductId(productId);
    }
    
    @Override
    public List<Review> getReviewsBySellerId(UUID sellerId) {
        if (sellerId == null) {
            throw new IllegalArgumentException("Seller ID cannot be null");
        }
        return reviewRepository.findBySellerId(sellerId);
    }
    
    @Override
    public List<Review> getRecentReviewsByProductId(UUID productId, int limit) {
        if (productId == null) {
            throw new IllegalArgumentException("Product ID cannot be null");
        }
        if (limit <= 0) {
            throw new IllegalArgumentException("Limit must be positive");
        }
        
        List<Review> allReviews = reviewRepository.findByProductId(productId);
        return allReviews.stream()
                .limit(limit)
                .toList();
    }
    
    @Override
    public List<Review> getAllReviews() {
        return reviewRepository.findAll();
    }
    
    @Override
    public List<Review> getReviewsByRating(Integer rating) {
        if (rating == null || rating < 1 || rating > 5) {
            throw new IllegalArgumentException("Rating must be between 1 and 5");
        }
        return reviewRepository.findByRating(rating);
    }
    
    @Override
    public List<Review> getReviewsByVerifiedPurchase(Boolean isVerifiedPurchase) {
        if (isVerifiedPurchase == null) {
            throw new IllegalArgumentException("Verified purchase status cannot be null");
        }
        return reviewRepository.findByIsVerifiedPurchase(isVerifiedPurchase);
    }
    
    @Override
    public boolean deleteReview(UUID id) {
        if (!reviewRepository.existsById(id)) {
            return false;
        }
        return reviewRepository.deleteById(id);
    }
    
    @Override
    public Double calculateAverageRatingForProduct(UUID productId) {
        if (productId == null) {
            throw new IllegalArgumentException("Product ID cannot be null");
        }
        
        List<Review> reviews = reviewRepository.findByProductId(productId);
        if (reviews.isEmpty()) {
            return 0.0;
        }
        
        double totalRating = reviews.stream()
                .mapToInt(Review::getRating)
                .sum();
        
        return totalRating / reviews.size();
    }
    
    @Override
    public Double calculateAverageRatingForSeller(UUID sellerId) {
        if (sellerId == null) {
            throw new IllegalArgumentException("Seller ID cannot be null");
        }
        
        List<Review> reviews = reviewRepository.findBySellerId(sellerId);
        if (reviews.isEmpty()) {
            return 0.0;
        }
        
        double totalRating = reviews.stream()
                .mapToInt(Review::getRating)
                .sum();
        
        return totalRating / reviews.size();
    }
} 