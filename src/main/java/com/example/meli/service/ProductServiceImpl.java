package com.example.meli.service;

import com.example.meli.dto.CreateProductRequest;
import com.example.meli.dto.ProductDetailResponse;
import com.example.meli.model.Product;
import com.example.meli.model.Seller;
import com.example.meli.model.Review;
import com.example.meli.repository.ProductRepository;
import com.example.meli.repository.SellerRepository;
import com.example.meli.repository.ReviewRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

/**
 * Implementation of ProductService interface.
 * This class contains the business logic for product operations.
 */
@Service
public class ProductServiceImpl implements ProductService {
    
    private final ProductRepository productRepository;
    private final SellerRepository sellerRepository;
    private final ReviewRepository reviewRepository;
    
    @Autowired
    public ProductServiceImpl(ProductRepository productRepository, 
                           SellerRepository sellerRepository,
                           ReviewRepository reviewRepository) {
        this.productRepository = productRepository;
        this.sellerRepository = sellerRepository;
        this.reviewRepository = reviewRepository;
    }
    
    @Override
    public Product createProduct(CreateProductRequest request) {
        // Create a new product from the request
        Product product = new Product(
            request.getName(),
            request.getDescription(),
            request.getPrice(),
            request.getCategory(),
            request.getStock()
        );
        
        // Set Mercado Libre specific fields
        if (request.getSellerId() != null) {
            product.setSellerId(request.getSellerId());
        }
        if (request.getBrand() != null) {
            product.setBrand(request.getBrand());
        }
        if (request.getModel() != null) {
            product.setModel(request.getModel());
        }
        if (request.getCondition() != null) {
            product.setCondition(request.getCondition());
        }
        if (request.getWarranty() != null) {
            product.setWarranty(request.getWarranty());
        }
        if (request.getShippingInfo() != null) {
            product.setShippingInfo(request.getShippingInfo());
        }
        if (request.getPaymentMethods() != null) {
            product.setPaymentMethods(request.getPaymentMethods());
        }
        if (request.getIsFreeShipping() != null) {
            product.setIsFreeShipping(request.getIsFreeShipping());
        }
        if (request.getIsImmediateDelivery() != null) {
            product.setIsImmediateDelivery(request.getIsImmediateDelivery());
        }
        if (request.getLocation() != null) {
            product.setLocation(request.getLocation());
        }
        if (request.getCity() != null) {
            product.setCity(request.getCity());
        }
        if (request.getCountry() != null) {
            product.setCountry(request.getCountry());
        }
        if (request.getTags() != null) {
            product.setTags(request.getTags());
        }
        if (request.getSpecifications() != null) {
            product.setSpecifications(request.getSpecifications());
        }
        
        // Save and return the product
        return productRepository.save(product);
    }
    
    @Override
    public Product getProductById(UUID id) {
        return productRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Product not found with id: " + id));
    }
    
    @Override
    public ProductDetailResponse getProductDetails(UUID id) {
        // Get the product
        Product product = getProductById(id);
        
        // Get the seller if product has a seller ID
        Seller seller = null;
        if (product.getSellerId() != null) {
            seller = sellerRepository.findById(product.getSellerId()).orElse(null);
        }
        
        // Get reviews for the product
        List<Review> reviews = reviewRepository.findByProductId(id);
        
        // Get related product IDs
        List<UUID> relatedProductIds = getRelatedProductIds(id);
        
        // Create and return the comprehensive response
        return new ProductDetailResponse(product, seller, null, reviews, relatedProductIds);
    }
    
    @Override
    public List<Product> getAllProducts() {
        return productRepository.findAll();
    }
    
    @Override
    public List<Product> getProductsByCategory(String category) {
        if (category == null || category.trim().isEmpty()) {
            throw new IllegalArgumentException("Category cannot be null or empty");
        }
        return productRepository.findByCategory(category.trim());
    }
    
    @Override
    public List<UUID> getRelatedProductIds(UUID productId) {
        Product currentProduct = getProductById(productId);
        
        // Find products in the same category but from different sellers
        List<Product> sameCategoryProducts = productRepository.findByCategory(currentProduct.getCategory());
        
        return sameCategoryProducts.stream()
                .filter(product -> !product.getId().equals(productId)) // Exclude current product
                .filter(product -> !product.getSellerId().equals(currentProduct.getSellerId())) // Different seller
                .limit(5) // Limit to 5 related products
                .map(Product::getId)
                .collect(Collectors.toList());
    }
    
    @Override
    public boolean deleteProduct(UUID id) {
        if (!productRepository.existsById(id)) {
            return false;
        }
        return productRepository.deleteById(id);
    }
} 