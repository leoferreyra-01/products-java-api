package com.example.meli.controller;

import com.example.meli.dto.CreateReviewRequest;
import com.example.meli.model.Review;
import com.example.meli.service.ReviewService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;
import java.util.Map;

/**
 * REST Controller for Review operations.
 * Handles CRUD operations for product reviews.
 */
@RestController
@RequestMapping("/api/reviews")
@CrossOrigin(origins = "*")
public class ReviewController {

    private final ReviewService reviewService;

    @Autowired
    public ReviewController(ReviewService reviewService) {
        this.reviewService = reviewService;
    }

    /**
     * Create a new review
     */
    @PostMapping
    public ResponseEntity<Review> createReview(@Valid @RequestBody CreateReviewRequest request) {
        Review review = reviewService.createReview(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(review);
    }

    /**
     * Get all reviews
     */
    @GetMapping
    public ResponseEntity<List<Review>> getAllReviews() {
        List<Review> reviews = reviewService.getAllReviews();
        return ResponseEntity.ok(reviews);
    }

    /**
     * Get review by ID
     */
    @GetMapping("/{id}")
    public ResponseEntity<Review> getReviewById(@PathVariable UUID id) {
        try {
            Review review = reviewService.getReviewById(id);
            return ResponseEntity.ok(review);
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }

    /**
     * Get reviews by product ID
     */
    @GetMapping("/product/{productId}")
    public ResponseEntity<List<Review>> getReviewsByProduct(@PathVariable UUID productId) {
        List<Review> reviews = reviewService.getReviewsByProductId(productId);
        return ResponseEntity.ok(reviews);
    }

    /**
     * Get reviews by seller ID
     */
    @GetMapping("/seller/{sellerId}")
    public ResponseEntity<List<Review>> getReviewsBySeller(@PathVariable UUID sellerId) {
        List<Review> reviews = reviewService.getReviewsBySellerId(sellerId);
        return ResponseEntity.ok(reviews);
    }

    /**
     * Get recent reviews
     */
    @GetMapping("/recent")
    public ResponseEntity<List<Review>> getRecentReviews() {
        // Get recent reviews from the first product (you can modify this logic)
        List<Review> allReviews = reviewService.getAllReviews();
        List<Review> recentReviews = allReviews.stream()
                .sorted((r1, r2) -> r2.getReviewDate().compareTo(r1.getReviewDate()))
                .limit(5)
                .toList();
        return ResponseEntity.ok(recentReviews);
    }

    /**
     * Get reviews by rating
     */
    @GetMapping("/rating/{rating}")
    public ResponseEntity<List<Review>> getReviewsByRating(@PathVariable Integer rating) {
        List<Review> reviews = reviewService.getReviewsByRating(rating);
        return ResponseEntity.ok(reviews);
    }

    /**
     * Get verified purchase reviews
     */
    @GetMapping("/verified")
    public ResponseEntity<List<Review>> getVerifiedPurchaseReviews() {
        List<Review> reviews = reviewService.getReviewsByVerifiedPurchase(true);
        return ResponseEntity.ok(reviews);
    }

    /**
     * Delete review by ID
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteReview(@PathVariable UUID id) {
        boolean deleted = reviewService.deleteReview(id);
        if (deleted) {
            return ResponseEntity.noContent().build();
        }
        return ResponseEntity.notFound().build();
    }

    /**
     * Get average rating for a product
     */
    @GetMapping("/average/product/{productId}")
    public ResponseEntity<Object> getAverageRatingForProduct(@PathVariable UUID productId) {
        Double averageRating = reviewService.calculateAverageRatingForProduct(productId);
        return ResponseEntity.ok(Map.of("productId", productId, "averageRating", averageRating));
    }

    /**
     * Get average rating for a seller
     */
    @GetMapping("/average/seller/{sellerId}")
    public ResponseEntity<Object> getAverageRatingForSeller(@PathVariable UUID sellerId) {
        Double averageRating = reviewService.calculateAverageRatingForSeller(sellerId);
        return ResponseEntity.ok(Map.of("sellerId", sellerId, "averageRating", averageRating));
    }
} 