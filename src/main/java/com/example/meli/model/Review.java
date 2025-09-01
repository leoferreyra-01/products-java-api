package com.example.meli.model;

import java.time.LocalDateTime;
import java.util.UUID;

public class Review {
    
    private UUID id;
    private UUID productId;
    private UUID sellerId;
    private String reviewerName;
    private String reviewerUsername;
    private Integer rating; // 1-5 stars
    private String title;
    private String comment;
    private String reviewType; // "Purchase", "General"
    private Boolean isVerifiedPurchase;
    private LocalDateTime purchaseDate;
    private LocalDateTime reviewDate;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;

    // Default constructor
    public Review() {
        this.id = UUID.randomUUID();
        this.createdAt = LocalDateTime.now();
        this.updatedAt = LocalDateTime.now();
        this.reviewDate = LocalDateTime.now();
    }

    // Constructor with parameters
    public Review(UUID productId, UUID sellerId, String reviewerName, String reviewerUsername, 
                  Integer rating, String title, String comment) {
        this();
        this.productId = productId;
        this.sellerId = sellerId;
        this.reviewerName = reviewerName;
        this.reviewerUsername = reviewerUsername;
        this.rating = rating;
        this.title = title;
        this.comment = comment;
        this.reviewType = "General";
        this.isVerifiedPurchase = false;
    }

    // Getters and Setters
    public UUID getId() {
        return id;
    }

    public void setId(UUID id) {
        this.id = id;
    }

    public UUID getProductId() {
        return productId;
    }

    public void setProductId(UUID productId) {
        this.productId = productId;
        this.updatedAt = LocalDateTime.now();
    }

    public UUID getSellerId() {
        return sellerId;
    }

    public void setSellerId(UUID sellerId) {
        this.sellerId = sellerId;
        this.updatedAt = LocalDateTime.now();
    }

    public String getReviewerName() {
        return reviewerName;
    }

    public void setReviewerName(String reviewerName) {
        this.reviewerName = reviewerName;
        this.updatedAt = LocalDateTime.now();
    }

    public String getReviewerUsername() {
        return reviewerUsername;
    }

    public void setReviewerUsername(String reviewerUsername) {
        this.reviewerUsername = reviewerUsername;
        this.updatedAt = LocalDateTime.now();
    }

    public Integer getRating() {
        return rating;
    }

    public void setRating(Integer rating) {
        this.rating = rating;
        this.updatedAt = LocalDateTime.now();
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
        this.updatedAt = LocalDateTime.now();
    }

    public String getComment() {
        return comment;
    }

    public void setComment(String comment) {
        this.comment = comment;
        this.updatedAt = LocalDateTime.now();
    }

    public String getReviewType() {
        return reviewType;
    }

    public void setReviewType(String reviewType) {
        this.reviewType = reviewType;
        this.updatedAt = LocalDateTime.now();
    }

    public Boolean getIsVerifiedPurchase() {
        return isVerifiedPurchase;
    }

    public void setIsVerifiedPurchase(Boolean isVerifiedPurchase) {
        this.isVerifiedPurchase = isVerifiedPurchase;
        this.updatedAt = LocalDateTime.now();
    }

    public LocalDateTime getPurchaseDate() {
        return purchaseDate;
    }

    public void setPurchaseDate(LocalDateTime purchaseDate) {
        this.purchaseDate = purchaseDate;
        this.updatedAt = LocalDateTime.now();
    }

    public LocalDateTime getReviewDate() {
        return reviewDate;
    }

    public void setReviewDate(LocalDateTime reviewDate) {
        this.reviewDate = reviewDate;
        this.updatedAt = LocalDateTime.now();
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }

    public LocalDateTime getUpdatedAt() {
        return updatedAt;
    }

    public void setUpdatedAt(LocalDateTime updatedAt) {
        this.updatedAt = updatedAt;
    }

    @Override
    public String toString() {
        return "Review{" +
                "id=" + id +
                ", productId=" + productId +
                ", sellerId=" + sellerId +
                ", reviewerName='" + reviewerName + '\'' +
                ", reviewerUsername='" + reviewerUsername + '\'' +
                ", rating=" + rating +
                ", title='" + title + '\'' +
                ", comment='" + comment + '\'' +
                ", reviewType='" + reviewType + '\'' +
                ", isVerifiedPurchase=" + isVerifiedPurchase +
                ", reviewDate=" + reviewDate +
                '}';
    }
} 