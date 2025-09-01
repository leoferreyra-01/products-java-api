package com.example.meli.dto;

import com.example.meli.model.Product;
import com.example.meli.model.ProductImage;
import com.example.meli.model.Review;
import com.example.meli.model.Seller;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

/**
 * Comprehensive response DTO for product detail pages.
 * This contains all the information needed to render a Mercado Libre item detail page.
 */
public class ProductDetailResponse {
    
    // Basic product information
    private UUID id;
    private String name;
    private String description;
    private BigDecimal price;
    private String category;
    private Integer stock;
    private String brand;
    private String model;
    private String condition;
    private String warranty;
    private String status;
    
    // Seller information
    private SellerInfo seller;
    
    // Images
    private List<ImageInfo> images;
    private ImageInfo primaryImage;
    
    // Reviews and ratings
    private Double averageRating;
    private Integer totalReviews;
    private List<ReviewInfo> recentReviews;
    
    // Shipping and payment
    private String shippingInfo;
    private String paymentMethods;
    private Boolean isFreeShipping;
    private Boolean isImmediateDelivery;
    private String location;
    private String city;
    private String country;
    
    // Additional information
    private List<String> tags;
    private List<String> specifications;
    private Integer totalSales;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
    
    // Related products (IDs for now, can be expanded later)
    private List<UUID> relatedProductIds;
    
    // Nested classes for better organization
    public static class SellerInfo {
        private UUID id;
        private String name;
        private String username;
        private String location;
        private String city;
        private String country;
        private Double rating;
        private Integer totalSales;
        private Integer totalReviews;
        private String sellerType;
        private Boolean isVerified;
        private LocalDateTime memberSince;
        
        // Constructors
        public SellerInfo() {}
        
        public SellerInfo(Seller seller) {
            this.id = seller.getId();
            this.name = seller.getName();
            this.username = seller.getUsername();
            this.location = seller.getLocation();
            this.city = seller.getCity();
            this.country = seller.getCountry();
            this.rating = seller.getRating();
            this.totalSales = seller.getTotalSales();
            this.totalReviews = seller.getTotalReviews();
            this.sellerType = seller.getSellerType();
            this.isVerified = seller.getIsVerified();
            this.memberSince = seller.getMemberSince();
        }
        
        // Getters and Setters
        public UUID getId() { return id; }
        public void setId(UUID id) { this.id = id; }
        
        public String getName() { return name; }
        public void setName(String name) { this.name = name; }
        
        public String getUsername() { return username; }
        public void setUsername(String username) { this.username = username; }
        
        public String getLocation() { return location; }
        public void setLocation(String location) { this.location = location; }
        
        public String getCity() { return city; }
        public void setCity(String city) { this.city = city; }
        
        public String getCountry() { return country; }
        public void setCountry(String country) { this.country = country; }
        
        public Double getRating() { return rating; }
        public void setRating(Double rating) { this.rating = rating; }
        
        public Integer getTotalSales() { return totalSales; }
        public void setTotalSales(Integer totalSales) { this.totalSales = totalSales; }
        
        public Integer getTotalReviews() { return totalReviews; }
        public void setTotalReviews(Integer totalReviews) { this.totalReviews = totalReviews; }
        
        public String getSellerType() { return sellerType; }
        public void setSellerType(String sellerType) { this.sellerType = sellerType; }
        
        public Boolean getIsVerified() { return isVerified; }
        public void setIsVerified(Boolean isVerified) { this.isVerified = isVerified; }
        
        public LocalDateTime getMemberSince() { return memberSince; }
        public void setMemberSince(LocalDateTime memberSince) { this.memberSince = memberSince; }
    }
    
    public static class ImageInfo {
        private UUID id;
        private String imageUrl;
        private String thumbnailUrl;
        private String altText;
        private Integer displayOrder;
        private Boolean isPrimary;
        private String imageType;
        
        // Constructors
        public ImageInfo() {}
        
        public ImageInfo(ProductImage image) {
            this.id = image.getId();
            this.imageUrl = image.getImageUrl();
            this.thumbnailUrl = image.getThumbnailUrl();
            this.altText = image.getAltText();
            this.displayOrder = image.getDisplayOrder();
            this.isPrimary = image.getIsPrimary();
            this.imageType = image.getImageType();
        }
        
        // Getters and Setters
        public UUID getId() { return id; }
        public void setId(UUID id) { this.id = id; }
        
        public String getImageUrl() { return imageUrl; }
        public void setImageUrl(String imageUrl) { this.imageUrl = imageUrl; }
        
        public String getThumbnailUrl() { return thumbnailUrl; }
        public void setThumbnailUrl(String thumbnailUrl) { this.thumbnailUrl = thumbnailUrl; }
        
        public String getAltText() { return altText; }
        public void setAltText(String altText) { this.altText = altText; }
        
        public Integer getDisplayOrder() { return displayOrder; }
        public void setDisplayOrder(Integer displayOrder) { this.displayOrder = displayOrder; }
        
        public Boolean getIsPrimary() { return isPrimary; }
        public void setIsPrimary(Boolean isPrimary) { this.isPrimary = isPrimary; }
        
        public String getImageType() { return imageType; }
        public void setImageType(String imageType) { this.imageType = imageType; }
    }
    
    public static class ReviewInfo {
        private UUID id;
        private String reviewerName;
        private String reviewerUsername;
        private Integer rating;
        private String title;
        private String comment;
        private String reviewType;
        private Boolean isVerifiedPurchase;
        private LocalDateTime reviewDate;
        
        // Constructors
        public ReviewInfo() {}
        
        public ReviewInfo(Review review) {
            this.id = review.getId();
            this.reviewerName = review.getReviewerName();
            this.reviewerUsername = review.getReviewerUsername();
            this.rating = review.getRating();
            this.title = review.getTitle();
            this.comment = review.getComment();
            this.reviewType = review.getReviewType();
            this.isVerifiedPurchase = review.getIsVerifiedPurchase();
            this.reviewDate = review.getReviewDate();
        }
        
        // Getters and Setters
        public UUID getId() { return id; }
        public void setId(UUID id) { this.id = id; }
        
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
        
        public LocalDateTime getReviewDate() { return reviewDate; }
        public void setReviewDate(LocalDateTime reviewDate) { this.reviewDate = reviewDate; }
    }
    
    // Main class constructors
    public ProductDetailResponse() {}
    
    public ProductDetailResponse(Product product, Seller seller, List<ProductImage> images, 
                               List<Review> reviews, List<UUID> relatedProductIds) {
        // Basic product information
        this.id = product.getId();
        this.name = product.getName();
        this.description = product.getDescription();
        this.price = product.getPrice();
        this.category = product.getCategory();
        this.stock = product.getStock();
        this.brand = product.getBrand();
        this.model = product.getModel();
        this.condition = product.getCondition();
        this.warranty = product.getWarranty();
        this.status = product.getStatus();
        
        // Seller information
        if (seller != null) {
            this.seller = new SellerInfo(seller);
        }
        
        // Images
        if (images != null && !images.isEmpty()) {
            this.images = images.stream()
                    .map(ImageInfo::new)
                    .sorted((i1, i2) -> Integer.compare(i1.getDisplayOrder(), i2.getDisplayOrder()))
                    .toList();
            
            this.primaryImage = this.images.stream()
                    .filter(ImageInfo::getIsPrimary)
                    .findFirst()
                    .orElse(this.images.get(0));
        }
        
        // Reviews and ratings
        this.averageRating = product.getAverageRating();
        this.totalReviews = product.getTotalReviews();
        if (reviews != null && !reviews.isEmpty()) {
            this.recentReviews = reviews.stream()
                    .map(ReviewInfo::new)
                    .sorted((r1, r2) -> r2.getReviewDate().compareTo(r1.getReviewDate()))
                    .limit(5) // Show only 5 most recent reviews
                    .toList();
        }
        
        // Shipping and payment
        this.shippingInfo = product.getShippingInfo();
        this.paymentMethods = product.getPaymentMethods();
        this.isFreeShipping = product.getIsFreeShipping();
        this.isImmediateDelivery = product.getIsImmediateDelivery();
        this.location = product.getLocation();
        this.city = product.getCity();
        this.country = product.getCountry();
        
        // Additional information
        this.tags = product.getTags();
        this.specifications = product.getSpecifications();
        this.totalSales = product.getTotalSales();
        this.createdAt = product.getCreatedAt();
        this.updatedAt = product.getUpdatedAt();
        
        // Related products
        this.relatedProductIds = relatedProductIds;
    }
    
    // Getters and Setters for main class
    public UUID getId() { return id; }
    public void setId(UUID id) { this.id = id; }
    
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    
    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }
    
    public BigDecimal getPrice() { return price; }
    public void setPrice(BigDecimal price) { this.price = price; }
    
    public String getCategory() { return category; }
    public void setCategory(String category) { this.category = category; }
    
    public Integer getStock() { return stock; }
    public void setStock(Integer stock) { this.stock = stock; }
    
    public String getBrand() { return brand; }
    public void setBrand(String brand) { this.brand = brand; }
    
    public String getModel() { return model; }
    public void setModel(String model) { this.model = model; }
    
    public String getCondition() { return condition; }
    public void setCondition(String condition) { this.condition = condition; }
    
    public String getWarranty() { return warranty; }
    public void setWarranty(String warranty) { this.warranty = warranty; }
    
    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
    
    public SellerInfo getSeller() { return seller; }
    public void setSeller(SellerInfo seller) { this.seller = seller; }
    
    public List<ImageInfo> getImages() { return images; }
    public void setImages(List<ImageInfo> images) { this.images = images; }
    
    public ImageInfo getPrimaryImage() { return primaryImage; }
    public void setPrimaryImage(ImageInfo primaryImage) { this.primaryImage = primaryImage; }
    
    public Double getAverageRating() { return averageRating; }
    public void setAverageRating(Double averageRating) { this.averageRating = averageRating; }
    
    public Integer getTotalReviews() { return totalReviews; }
    public void setTotalReviews(Integer totalReviews) { this.totalReviews = totalReviews; }
    
    public List<ReviewInfo> getRecentReviews() { return recentReviews; }
    public void setRecentReviews(List<ReviewInfo> recentReviews) { this.recentReviews = recentReviews; }
    
    public String getShippingInfo() { return shippingInfo; }
    public void setShippingInfo(String shippingInfo) { this.shippingInfo = shippingInfo; }
    
    public String getPaymentMethods() { return paymentMethods; }
    public void setPaymentMethods(String paymentMethods) { this.paymentMethods = paymentMethods; }
    
    public Boolean getIsFreeShipping() { return isFreeShipping; }
    public void setIsFreeShipping(Boolean isFreeShipping) { this.isFreeShipping = isFreeShipping; }
    
    public Boolean getIsImmediateDelivery() { return isImmediateDelivery; }
    public void setIsImmediateDelivery(Boolean isImmediateDelivery) { this.isImmediateDelivery = isImmediateDelivery; }
    
    public String getLocation() { return location; }
    public void setLocation(String location) { this.location = location; }
    
    public String getCity() { return city; }
    public void setCity(String city) { this.city = city; }
    
    public String getCountry() { return country; }
    public void setCountry(String country) { this.country = country; }
    
    public List<String> getTags() { return tags; }
    public void setTags(List<String> tags) { this.tags = tags; }
    
    public List<String> getSpecifications() { return specifications; }
    public void setSpecifications(List<String> specifications) { this.specifications = specifications; }
    
    public Integer getTotalSales() { return totalSales; }
    public void setTotalSales(Integer totalSales) { this.totalSales = totalSales; }
    
    public LocalDateTime getCreatedAt() { return createdAt; }
    public void setCreatedAt(LocalDateTime createdAt) { this.createdAt = createdAt; }
    
    public LocalDateTime getUpdatedAt() { return updatedAt; }
    public void setUpdatedAt(LocalDateTime updatedAt) { this.updatedAt = updatedAt; }
    
    public List<UUID> getRelatedProductIds() { return relatedProductIds; }
    public void setRelatedProductIds(List<UUID> relatedProductIds) { this.relatedProductIds = relatedProductIds; }
} 