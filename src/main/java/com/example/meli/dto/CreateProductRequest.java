package com.example.meli.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;
import java.math.BigDecimal;
import java.util.List;
import java.util.UUID;

public class CreateProductRequest {
    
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
    private List<String> tags;
    private List<String> specifications;

    // Default constructor
    public CreateProductRequest() {}

    // Constructor with parameters
    public CreateProductRequest(String name, String description, BigDecimal price, String category, Integer stock) {
        this.name = name;
        this.description = description;
        this.price = price;
        this.category = category;
        this.stock = stock;
        this.condition = "New";
        this.isFreeShipping = false;
        this.isImmediateDelivery = false;
    }
    
    // Enhanced constructor with Mercado Libre fields
    public CreateProductRequest(String name, String description, BigDecimal price, String category, Integer stock,
                              UUID sellerId, String brand, String model, String condition, String warranty,
                              String shippingInfo, String paymentMethods, Boolean isFreeShipping,
                              Boolean isImmediateDelivery, String location, String city, String country,
                              List<String> tags, List<String> specifications) {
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
        this.tags = tags;
        this.specifications = specifications;
    }

    // Getters and Setters
    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public BigDecimal getPrice() {
        return price;
    }

    public void setPrice(BigDecimal price) {
        this.price = price;
    }

    public String getCategory() {
        return category;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public Integer getStock() {
        return stock;
    }

    public void setStock(Integer stock) {
        this.stock = stock;
    }
    
    // Mercado Libre specific getters and setters
    public UUID getSellerId() { return sellerId; }
    public void setSellerId(UUID sellerId) { this.sellerId = sellerId; }
    
    public String getBrand() { return brand; }
    public void setBrand(String brand) { this.brand = brand; }
    
    public String getModel() { return model; }
    public void setModel(String model) { this.model = model; }
    
    public String getCondition() { return condition; }
    public void setCondition(String condition) { this.condition = condition; }
    
    public String getWarranty() { return warranty; }
    public void setWarranty(String warranty) { this.warranty = warranty; }
    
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

    @Override
    public String toString() {
        return "CreateProductRequest{" +
                "name='" + name + '\'' +
                ", description='" + description + '\'' +
                ", price=" + price +
                ", category='" + category + '\'' +
                ", stock=" + stock +
                ", sellerId=" + sellerId +
                ", brand='" + brand + '\'' +
                ", model='" + model + '\'' +
                ", condition='" + condition + '\'' +
                ", sellerId=" + sellerId +
                '}';
    }
} 