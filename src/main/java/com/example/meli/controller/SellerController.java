package com.example.meli.controller;

import com.example.meli.dto.CreateSellerRequest;
import com.example.meli.model.Seller;
import com.example.meli.service.SellerService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

/**
 * REST Controller for Seller operations.
 */
@RestController
@RequestMapping("/api/sellers")
@CrossOrigin(origins = "*")
public class SellerController {
    
    private final SellerService sellerService;
    
    @Autowired
    public SellerController(SellerService sellerService) {
        this.sellerService = sellerService;
    }
    
    /**
     * Create a new seller
     * POST /api/sellers
     */
    @PostMapping
    public ResponseEntity<Seller> createSeller(@Valid @RequestBody CreateSellerRequest request) {
        try {
            Seller createdSeller = sellerService.createSeller(request);
            return ResponseEntity.status(HttpStatus.CREATED).body(createdSeller);
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().build();
        }
    }
    
    /**
     * Get a seller by ID
     * GET /api/sellers/{id}
     */
    @GetMapping("/{id}")
    public ResponseEntity<Seller> getSellerById(@PathVariable UUID id) {
        try {
            Seller seller = sellerService.getSellerById(id);
            return ResponseEntity.ok(seller);
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }
    
    /**
     * Get a seller by username
     * GET /api/sellers/username/{username}
     */
    @GetMapping("/username/{username}")
    public ResponseEntity<Seller> getSellerByUsername(@PathVariable String username) {
        try {
            Seller seller = sellerService.getSellerByUsername(username);
            return ResponseEntity.ok(seller);
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }
    
    /**
     * Get all sellers
     * GET /api/sellers
     */
    @GetMapping
    public ResponseEntity<List<Seller>> getAllSellers() {
        List<Seller> sellers = sellerService.getAllSellers();
        return ResponseEntity.ok(sellers);
    }
    
    /**
     * Get sellers by city
     * GET /api/sellers/city/{city}
     */
    @GetMapping("/city/{city}")
    public ResponseEntity<List<Seller>> getSellersByCity(@PathVariable String city) {
        try {
            List<Seller> sellers = sellerService.getSellersByCity(city);
            return ResponseEntity.ok(sellers);
        } catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest().build();
        }
    }
    
    /**
     * Get sellers by country
     * GET /api/sellers/country/{country}
     */
    @GetMapping("/country/{country}")
    public ResponseEntity<List<Seller>> getSellersByCountry(@PathVariable String country) {
        try {
            List<Seller> sellers = sellerService.getSellersByCountry(country);
            return ResponseEntity.ok(sellers);
        } catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest().build();
        }
    }
    
    /**
     * Delete a seller by ID
     * DELETE /api/sellers/{id}
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteSeller(@PathVariable UUID id) {
        boolean deleted = sellerService.deleteSeller(id);
        if (deleted) {
            return ResponseEntity.noContent().build();
        } else {
            return ResponseEntity.notFound().build();
        }
    }
} 