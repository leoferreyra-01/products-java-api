package com.example.meli.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Size;
import java.util.UUID;

public class CreateReviewRequest {
    
    @NotNull(message = "Product ID is required")
    private UUID productId;
    
    @NotNull(message = "Seller ID is required")
    private UUID sellerId;
    
    @NotBlank(message = "Reviewer name is required")
    @Size(min = 1, max = 100, message = "Reviewer name must be between 1 and 100 characters")
    private String reviewerName;
    
    @NotBlank(message = "Reviewer username is required")
    @Size(min = 3, max = 50, message = "Reviewer username must be between 3 and 50 characters")
    private String reviewerUsername;
    
    @NotNull(message = "Rating is required")
    @Min(value = 1, message = "Rating must be at least 1")
    @Max(value = 5, message = "Rating must be at most 5")
    private Integer rating;
    
    @NotBlank(message = "Review title is required")
    @Size(min = 1, max = 200, message = "Review title must be between 1 and 200 characters")
    private String title;
    
    @NotBlank(message = "Review comment is required")
    @Size(min = 1, max = 1000, message = "Review comment must be between 1 and 1000 characters")
    private String comment;
    
    private String reviewType; // "Purchase", "General"
    private Boolean isVerifiedPurchase;

    // Default constructor
    public CreateReviewRequest() {
        this.reviewType = "General";
        this.isVerifiedPurchase = false;
    }

    // Constructor with parameters
    public CreateReviewRequest(UUID productId, UUID sellerId, String reviewerName, String reviewerUsername, 
                              Integer rating, String title, String comment) {
        this();
        this.productId = productId;
        this.sellerId = sellerId;
        this.reviewerName = reviewerName;
        this.reviewerUsername = reviewerUsername;
        this.rating = rating;
        this.title = title;
        this.comment = comment;
    }

    // Getters and Setters
    public UUID getProductId() { return productId; }
    public void setProductId(UUID productId) { this.productId = productId; }

    public UUID getSellerId() { return sellerId; }
    public void setSellerId(UUID sellerId) { this.sellerId = sellerId; }

    public String getReviewerName() { return reviewerName; }
    public void setReviewerName(String reviewerName) { this.reviewerName = reviewerName; }

    public String getReviewerUsername() { return reviewerUsername; }
    public void setReviewerUsername(String reviewerUsername) { this.reviewerUsername = reviewerUsername; }

    public Integer getRating() { return rating; }
    public void setRating(Integer rating) { this.rating = rating; }

    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }

    public String getComment() { return comment; }
    public void setComment(String comment) { this.comment = comment; }

    public String getReviewType() { return reviewType; }
    public void setReviewType(String reviewType) { this.reviewType = reviewType; }

    public Boolean getIsVerifiedPurchase() { return isVerifiedPurchase; }
    public void setIsVerifiedPurchase(Boolean isVerifiedPurchase) { this.isVerifiedPurchase = isVerifiedPurchase; }

    @Override
    public String toString() {
        return "CreateReviewRequest{" +
                "productId=" + productId +
                ", sellerId=" + sellerId +
                ", reviewerName='" + reviewerName + '\'' +
                ", reviewerUsername='" + reviewerUsername + '\'' +
                ", rating=" + rating +
                ", title='" + title + '\'' +
                ", comment='" + comment + '\'' +
                ", reviewType='" + reviewType + '\'' +
                ", isVerifiedPurchase=" + isVerifiedPurchase +
                '}';
    }
} 