package com.example.meli.model;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

public class Product {
    
    private UUID id;
    
    @NotBlank(message = "Product name is required")
    @Size(min = 1, max = 100, message = "Product name must be between 1 and 100 characters")
    private String name;
    
    @NotBlank(message = "Product description is required")
    @Size(min = 1, max = 500, message = "Product description must be between 1 and 500 characters")
    private String description;
    
    @NotNull(message = "Product price is required")
    @Positive(message = "Product price must be positive")
    private BigDecimal price;
    
    @NotBlank(message = "Product category is required")
    @Size(min = 1, max = 50, message = "Product category must be between 1 and 50 characters")
    private String category;
    
    @NotNull(message = "Product stock is required")
    @Positive(message = "Product stock must be positive")
    private Integer stock;
    
    // Mercado Libre specific fields
    private UUID sellerId;
    private String brand;
    private String model;
    private String condition; // "New", "Used", "Refurbished"
    private String warranty;
    private String shippingInfo;
    private String paymentMethods;
    private Boolean isFreeShipping;
    private Boolean isImmediateDelivery;
    private String location;
    private String city;
    private String country;
    private Double averageRating;
    private Integer totalReviews;
    private Integer totalSales;
    private String status; // "Active", "Inactive", "Sold"
    private List<String> tags;
    private List<String> specifications; // Key-value pairs like "Color: Red", "Size: Large"
    
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;

    // Default constructor
    public Product() {
        this.id = UUID.randomUUID();
        this.createdAt = LocalDateTime.now();
        this.updatedAt = LocalDateTime.now();
    }

    // Constructor with parameters
    public Product(String name, String description, BigDecimal price, String category, Integer stock) {
        this();
        this.name = name;
        this.description = description;
        this.price = price;
        this.category = category;
        this.stock = stock;
        this.condition = "New";
        this.status = "Active";
        this.isFreeShipping = false;
        this.isImmediateDelivery = false;
        this.averageRating = 0.0;
        this.totalReviews = 0;
        this.totalSales = 0;
    }

    // Constructor with ID (for updates)
    public Product(UUID id, String name, String description, BigDecimal price, String category, Integer stock) {
        this.id = id;
        this.name = name;
        this.description = description;
        this.price = price;
        this.category = category;
        this.stock = stock;
        this.condition = "New";
        this.status = "Active";
        this.isFreeShipping = false;
        this.isImmediateDelivery = false;
        this.averageRating = 0.0;
        this.totalReviews = 0;
        this.totalSales = 0;
        this.createdAt = LocalDateTime.now();
        this.updatedAt = LocalDateTime.now();
    }

    // Enhanced constructor with Mercado Libre fields
    public Product(String name, String description, BigDecimal price, String category, Integer stock,
                   UUID sellerId, String brand, String model, String condition, String warranty,
                   String shippingInfo, String paymentMethods, Boolean isFreeShipping,
                   Boolean isImmediateDelivery, String location, String city, String country) {
        this(name, description, price, category, stock);
        this.sellerId = sellerId;
        this.brand = brand;
        this.model = model;
        this.condition = condition;
        this.warranty = warranty;
        this.shippingInfo = shippingInfo;
        this.paymentMethods = paymentMethods;
        this.isFreeShipping = isFreeShipping;
        this.isImmediateDelivery = isImmediateDelivery;
        this.location = location;
        this.city = city;
        this.country = country;
    }

    // Getters and Setters
    public UUID getId() {
        return id;
    }

    public void setId(UUID id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
        this.updatedAt = LocalDateTime.now();
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
        this.updatedAt = LocalDateTime.now();
    }

    public BigDecimal getPrice() {
        return price;
    }

    public void setPrice(BigDecimal price) {
        this.price = price;
        this.updatedAt = LocalDateTime.now();
    }

    public String getCategory() {
        return category;
    }

    public void setCategory(String category) {
        this.category = category;
        this.updatedAt = LocalDateTime.now();
    }

    public Integer getStock() {
        return stock;
    }

    public void setStock(Integer stock) {
        this.stock = stock;
        this.updatedAt = LocalDateTime.now();
    }

    // Mercado Libre specific getters and setters
    public UUID getSellerId() {
        return sellerId;
    }

    public void setSellerId(UUID sellerId) {
        this.sellerId = sellerId;
        this.updatedAt = LocalDateTime.now();
    }

    public String getBrand() {
        return brand;
    }

    public void setBrand(String brand) {
        this.brand = brand;
        this.updatedAt = LocalDateTime.now();
    }

    public String getModel() {
        return model;
    }

    public void setModel(String model) {
        this.model = model;
        this.updatedAt = LocalDateTime.now();
    }

    public String getCondition() {
        return condition;
    }

    public void setCondition(String condition) {
        this.condition = condition;
        this.updatedAt = LocalDateTime.now();
    }

    public String getWarranty() {
        return warranty;
    }

    public void setWarranty(String warranty) {
        this.warranty = warranty;
        this.updatedAt = LocalDateTime.now();
    }

    public String getShippingInfo() {
        return shippingInfo;
    }

    public void setShippingInfo(String shippingInfo) {
        this.shippingInfo = shippingInfo;
        this.updatedAt = LocalDateTime.now();
    }

    public String getPaymentMethods() {
        return paymentMethods;
    }

    public void setPaymentMethods(String paymentMethods) {
        this.paymentMethods = paymentMethods;
        this.updatedAt = LocalDateTime.now();
    }

    public Boolean getIsFreeShipping() {
        return isFreeShipping;
    }

    public void setIsFreeShipping(Boolean isFreeShipping) {
        this.isFreeShipping = isFreeShipping;
        this.updatedAt = LocalDateTime.now();
    }

    public Boolean getIsImmediateDelivery() {
        return isImmediateDelivery;
    }

    public void setIsImmediateDelivery(Boolean isImmediateDelivery) {
        this.isImmediateDelivery = isImmediateDelivery;
        this.updatedAt = LocalDateTime.now();
    }

    public String getLocation() {
        return location;
    }

    public void setLocation(String location) {
        this.location = location;
        this.updatedAt = LocalDateTime.now();
    }

    public String getCity() {
        return city;
    }

    public void setCity(String city) {
        this.city = city;
        this.updatedAt = LocalDateTime.now();
    }

    public String getCountry() {
        return country;
    }

    public void setCountry(String country) {
        this.country = country;
        this.updatedAt = LocalDateTime.now();
    }

    public Double getAverageRating() {
        return averageRating;
    }

    public void setAverageRating(Double averageRating) {
        this.averageRating = averageRating;
        this.updatedAt = LocalDateTime.now();
    }

    public Integer getTotalReviews() {
        return totalReviews;
    }

    public void setTotalReviews(Integer totalReviews) {
        this.totalReviews = totalReviews;
        this.updatedAt = LocalDateTime.now();
    }

    public Integer getTotalSales() {
        return totalSales;
    }

    public void setTotalSales(Integer totalSales) {
        this.totalSales = totalSales;
        this.updatedAt = LocalDateTime.now();
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
        this.updatedAt = LocalDateTime.now();
    }

    public List<String> getTags() {
        return tags;
    }

    public void setTags(List<String> tags) {
        this.tags = tags;
        this.updatedAt = LocalDateTime.now();
    }

    public List<String> getSpecifications() {
        return specifications;
    }

    public void setSpecifications(List<String> specifications) {
        this.specifications = specifications;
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
        return "Product{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", description='" + description + '\'' +
                ", price=" + price +
                ", category='" + category + '\'' +
                ", stock=" + stock +
                ", sellerId=" + sellerId +
                ", brand='" + brand + '\'' +
                ", model='" + model + '\'' +
                ", condition='" + condition + '\'' +
                ", status='" + status + '\'' +
                ", averageRating=" + averageRating +
                ", totalReviews=" + totalReviews +
                ", createdAt=" + createdAt +
                ", updatedAt=" + updatedAt +
                '}';
    }
} 