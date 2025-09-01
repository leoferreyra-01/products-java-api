package com.example.meli.model;

import java.time.LocalDateTime;
import java.util.UUID;

public class Seller {
    
    private UUID id;
    private String name;
    private String username;
    private String email;
    private String phone;
    private String location;
    private String city;
    private String country;
    private Double rating;
    private Integer totalSales;
    private Integer totalReviews;
    private String sellerType; // "Individual", "Business", "Verified"
    private Boolean isVerified;
    private LocalDateTime memberSince;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;

    // Default constructor
    public Seller() {
        this.id = UUID.randomUUID();
        this.createdAt = LocalDateTime.now();
        this.updatedAt = LocalDateTime.now();
    }

    // Constructor with parameters
    public Seller(String name, String username, String email, String location, String city, String country) {
        this();
        this.name = name;
        this.username = username;
        this.email = email;
        this.location = location;
        this.city = city;
        this.country = country;
        this.rating = 0.0;
        this.totalSales = 0;
        this.totalReviews = 0;
        this.sellerType = "Individual";
        this.isVerified = false;
        this.memberSince = LocalDateTime.now();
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

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
        this.updatedAt = LocalDateTime.now();
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
        this.updatedAt = LocalDateTime.now();
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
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

    public Double getRating() {
        return rating;
    }

    public void setRating(Double rating) {
        this.rating = rating;
        this.updatedAt = LocalDateTime.now();
    }

    public Integer getTotalSales() {
        return totalSales;
    }

    public void setTotalSales(Integer totalSales) {
        this.totalSales = totalSales;
        this.updatedAt = LocalDateTime.now();
    }

    public Integer getTotalReviews() {
        return totalReviews;
    }

    public void setTotalReviews(Integer totalReviews) {
        this.totalReviews = totalReviews;
        this.updatedAt = LocalDateTime.now();
    }

    public String getSellerType() {
        return sellerType;
    }

    public void setSellerType(String sellerType) {
        this.sellerType = sellerType;
        this.updatedAt = LocalDateTime.now();
    }

    public Boolean getIsVerified() {
        return isVerified;
    }

    public void setIsVerified(Boolean isVerified) {
        this.isVerified = isVerified;
        this.updatedAt = LocalDateTime.now();
    }

    public LocalDateTime getMemberSince() {
        return memberSince;
    }

    public void setMemberSince(LocalDateTime memberSince) {
        this.memberSince = memberSince;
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
        return "Seller{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", username='" + username + '\'' +
                ", email='" + email + '\'' +
                ", location='" + location + '\'' +
                ", city='" + city + '\'' +
                ", country='" + country + '\'' +
                ", rating=" + rating +
                ", totalSales=" + totalSales +
                ", totalReviews=" + totalReviews +
                ", sellerType='" + sellerType + '\'' +
                ", isVerified=" + isVerified +
                ", memberSince=" + memberSince +
                '}';
    }
} 