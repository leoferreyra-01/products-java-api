# 🚀 MELI Product API

A **Spring Boot REST API** project built with **Java 17** and **Spring Boot 3.2.0**, implementing clean architecture principles and SOLID design patterns.

## ✨ **Features**

- **Spring Boot 3.2.0** - Latest stable version with Java 17 support
- **Clean Architecture** - Separation of concerns with Controller, Service, and Repository layers
- **SOLID Principles** - Single Responsibility, Open/Closed, Liskov Substitution, Interface Segregation, Dependency Inversion
- **Design Patterns** - Repository Pattern, Service Layer Pattern, DTO Pattern
- **RESTful API** - Clean REST endpoints with proper HTTP methods
- **Input Validation** - Bean Validation with custom error messages
- **JSON Persistence** - Local data storage using JSON files (no database required)
- **Exception Handling** - Global exception handler with consistent error responses
- **Actuator** - Health checks and monitoring endpoints
- **DevTools** - Hot reload for development
- **Cross-Origin Support** - CORS enabled for frontend integration

## 📋 **Prerequisites**

### **Required Software:**
- **Java 17** or higher
- **Maven 3.6** or higher

## 🏃‍♂️ **Quick Start**

### **1. Setup Instructions**

📖 **[Follow the detailed setup and run instructions in run.md](./run.md)**

### **2. Verify the API**

The API will be available at `http://localhost:3000`

## 🌐 **Available Endpoints**

### **🩺 Health & Monitoring**
- **Health Check**: `GET /api/health`
- **Actuator Health**: `GET /actuator/health`
- **Actuator Info**: `GET /actuator/info`
- **Actuator Metrics**: `GET /actuator/metrics`

### **📦 Products Management**
- **Get All Products**: `GET /api/products`
- **Get Product by ID**: `GET /api/products/{id}`
- **Get Products by Category**: `GET /api/products/category/{category}`
- **Create Product**: `POST /api/products`
- **Delete Product**: `DELETE /api/products/{id}`
- **Get Product Details**: `GET /api/products/{id}/details`

### **👤 Sellers Management**
- **Get All Sellers**: `GET /api/sellers`
- **Get Seller by ID**: `GET /api/sellers/{id}`
- **Get Seller by Username**: `GET /api/sellers/username/{username}`
- **Get Sellers by City**: `GET /api/sellers/city/{city}`
- **Get Sellers by Country**: `GET /api/sellers/country/{country}`
- **Create Seller**: `POST /api/sellers`
- **Delete Seller**: `DELETE /api/sellers/{id}`

### **⭐ Reviews Management**
- **Get All Reviews**: `GET /api/reviews`
- **Get Review by ID**: `GET /api/reviews/{id}`
- **Get Reviews by Product**: `GET /api/reviews/product/{productId}`
- **Get Reviews by Seller**: `GET /api/reviews/seller/{sellerId}`
- **Get Recent Reviews**: `GET /api/reviews/recent`
- **Get Reviews by Rating**: `GET /api/reviews/rating/{rating}`
- **Get Verified Purchase Reviews**: `GET /api/reviews/verified`
- **Create Review**: `POST /api/reviews`
- **Delete Review**: `DELETE /api/reviews/{id}`
- **Get Average Rating**: `GET /api/reviews/average/product/{productId}`
- **Get Seller Average Rating**: `GET /api/reviews/average/seller/{sellerId}`

## 🧪 **API Testing Examples**

### **1. Health & Monitoring Tests**
```bash
# Health Check
curl -H "X-API-Key: YOUR_API_KEY" http://localhost:3000/api/health

# Actuator Health
curl -H "X-API-Key: YOUR_API_KEY" http://localhost:3000/actuator/health

# Actuator Info
curl -H "X-API-Key: YOUR_API_KEY" http://localhost:3000/actuator/info
```

### **2. Sellers Management Tests**
```bash
# Create a Seller
curl -X POST http://localhost:3000/api/sellers \
  -H "Content-Type: application/json" \
  -H "X-API-Key: YOUR_API_KEY" \
  -d '{
    "name": "Tech Store",
    "username": "techstore",
    "email": "contact@techstore.com",
    "phone": "+1-555-0123",
    "location": "123 Tech Street",
    "city": "San Francisco",
    "country": "USA"
  }'

# Get All Sellers
curl -H "X-API-Key: YOUR_API_KEY" http://localhost:3000/api/sellers

# Get Seller by Username
curl -H "X-API-Key: YOUR_API_KEY" http://localhost:3000/api/sellers/username/techstore

# Get Sellers by City
curl -H "X-API-Key: YOUR_API_KEY" http://localhost:3000/api/sellers/city/San%20Francisco
```

### **3. Products Management Tests**
```bash
# Create a Product
curl -X POST http://localhost:3000/api/products \
  -H "Content-Type: application/json" \
  -H "X-API-Key: YOUR_API_KEY" \
  -d '{
    "name": "MacBook Pro 16\" M3 Max",
    "description": "Powerful laptop for professionals",
    "price": 3499.99,
    "category": "Electronics",
    "stock": 25,
    "brand": "Apple",
    "model": "M3 Max",
    "condition": "New",
    "warranty": "1 Year",
    "isFreeShipping": true,
    "isImmediateDelivery": true,
    "location": "San Francisco",
    "city": "San Francisco",
    "country": "USA"
  }'

# Get All Products
curl -H "X-API-Key: YOUR_API_KEY" http://localhost:3000/api/products

# Get Product by ID (replace {id} with actual UUID)
curl -H "X-API-Key: YOUR_API_KEY" http://localhost:3000/api/products/{id}

# Get Products by Category
curl -H "X-API-Key: YOUR_API_KEY" http://localhost:3000/api/products/category/Electronics

# Get Product Details (comprehensive view)
curl -H "X-API-Key: YOUR_API_KEY" http://localhost:3000/api/products/{id}/details
```

### **4. Reviews Management Tests**
```bash
# Create a Review
curl -X POST http://localhost:3000/api/reviews \
  -H "Content-Type: application/json" \
  -H "X-API-Key: YOUR_API_KEY" \
  -d '{
    "productId": "PRODUCT_UUID_HERE",
    "sellerId": "SELLER_UUID_HERE",
    "rating": 5,
    "title": "Excellent Product!",
    "comment": "This laptop exceeded my expectations. Fast, reliable, and beautiful design.",
    "verifiedPurchase": true,
    "helpfulVotes": 12
  }'

# Get All Reviews
curl -H "X-API-Key: YOUR_API_KEY" http://localhost:3000/api/reviews

# Get Reviews by Product
curl -H "X-API-Key: YOUR_API_KEY" http://localhost:3000/api/reviews/product/PRODUCT_UUID_HERE

# Get Recent Reviews
curl -H "X-API-Key: YOUR_API_KEY" http://localhost:3000/api/reviews/recent

# Get Average Rating for Product
curl -H "X-API-Key: YOUR_API_KEY" http://localhost:3000/api/reviews/average/product/PRODUCT_UUID_HERE
```

## 📁 **Project Structure**

```
src/
├── main/
│   ├── java/
│   │   └── com/example/meli/
│   │       ├── MeliApiApplication.java          # Main Spring Boot application
│   │       ├── controller/
│   │       │   ├── HealthController.java        # Health check endpoints
│   │       │   ├── ProductController.java       # Product CRUD endpoints
│   │       │   ├── SellerController.java        # Seller CRUD endpoints
│   │       │   └── ReviewController.java        # Review CRUD endpoints
│   │       ├── service/
│   │       │   ├── ProductService.java          # Service interface
│   │       │   ├── ProductServiceImpl.java      # Service implementation
│   │       │   ├── SellerService.java           # Seller service interface
│   │       │   ├── SellerServiceImpl.java       # Seller service implementation
│   │       │   ├── ReviewService.java           # Review service interface
│   │       │   └── ReviewServiceImpl.java       # Review service implementation
│   │       ├── repository/
│   │       │   ├── ProductRepository.java       # Repository interface
│   │       │   ├── JsonProductRepository.java   # JSON-based implementation
│   │       │   ├── SellerRepository.java        # Seller repository interface
│   │       │   ├── JsonSellerRepository.java    # JSON-based seller implementation
│   │       │   ├── ReviewRepository.java        # Review repository interface
│   │       │   └── JsonReviewRepository.java    # JSON-based review implementation
│   │       ├── model/
│   │       │   ├── Product.java                 # Product domain model
│   │       │   ├── Seller.java                  # Seller domain model
│   │       │   ├── Review.java                  # Review domain model
│   │       │   └── ProductImage.java            # Product image model
│   │       ├── dto/
│   │       │   ├── CreateProductRequest.java    # Product creation DTO
│   │       │   ├── CreateSellerRequest.java     # Seller creation DTO
│   │       │   ├── CreateReviewRequest.java     # Review creation DTO
│   │       │   └── ProductDetailResponse.java   # Product details response DTO
│   │       └── exception/
│   │           └── GlobalExceptionHandler.java  # Global exception handling
│   └── resources/
│       └── application.yml                      # Application configuration
├── test/                                        # Unit tests
└── data/                                        # JSON files simulating database
    ├── products.json                           # Product data storage
    ├── sellers.json                            # Seller data storage
    └── reviews.json                            # Review data storage
```

## ⚙️ **Configuration**

The application can be configured through `src/main/resources/application.yml`:

- **Server Port**: 3000 (dev profile)
- **Context Path**: / (root)
- **Logging Level**: DEBUG for application classes
- **Actuator Endpoints**: health, info, metrics enabled

## 💾 **Data Persistence**

The API uses JSON files to simulate a database, stored in the `data/` folder:

- **`data/products.json`**: Product information with Mercado Libre fields
- **`data/sellers.json`**: Seller profiles and reputation data
- **`data/reviews.json`**: Product reviews and ratings

This approach provides:
- **Easy development**: No database setup required
- **Data persistence**: Information survives application restarts
- **Human-readable**: Easy to inspect and debug data

### **Testing**
Run tests with:
```bash
mvn test
```

## 🏗️ **Architecture & Design Patterns**

### **Architectural Decisions & Rationale**

#### **Why Clean Architecture?**
- **Separation of Concerns**: Clear boundaries between layers
- **Testability**: Each layer can be tested independently
- **Maintainability**: Changes in one layer don't affect others

#### **Why Interface-Based Design?**
- **Loose Coupling**: Dependencies on abstractions, not implementations
- **Testability**: Easy to mock dependencies for unit testing
- **Flexibility**: Can swap implementations without changing business logic

### **Clean Architecture Implementation**
- **Controller Layer**: Handles HTTP requests and responses
- **Service Layer**: Contains business logic and validation
- **Repository Layer**: Manages data persistence (JSON file)

### SOLID Principles
- **Single Responsibility**: Each class has one reason to change
- **Open/Closed**: Open for extension, closed for modification
- **Liskov Substitution**: Repository implementations are interchangeable
- **Interface Segregation**: Clients only depend on methods they use
- **Dependency Inversion**: High-level modules don't depend on low-level modules

### Design Patterns
- **Repository Pattern**: Abstracts data access logic
- **Service Layer Pattern**: Separates business logic from controllers
- **DTO Pattern**: Separates API contracts from domain models
- **Exception Handler Pattern**: Centralized error handling

## 🔧 **Technology Stack & Strategy**

### **Backend Technology Choices**

#### **Core Framework: Spring Boot 3.2.0**
- **Why Spring Boot**: Industry standard for Java enterprise applications
- **Version 3.2.0**: Latest stable release with Java 17+ support
- **Benefits**: Auto-configuration, embedded servers, production-ready features

#### **Java 17**
- **Why Java 17**: LTS version with modern language features
- **Key Features**: Records, pattern matching, sealed classes
- **Performance**: Improved garbage collection and startup times

#### **Build Tool: Maven**
- **Why Maven**: Standard dependency management for Java projects
- **Benefits**: Centralized dependency management, lifecycle management
- **Integration**: Excellent IDE support and CI/CD integration

### **GenAI Integration Strategy**

#### **Development Workflow Enhancement**
- **Code Generation**: AI-assisted scaffolding and boilerplate generation
- **Architecture Design**: AI-guided implementation of design patterns
- **Documentation**: AI-assisted comprehensive documentation creation
- **Testing**: AI-generated test scenarios and validation scripts

#### **Productivity Benefits**
- **Rapid Prototyping**: Quick iteration on architectural decisions
- **Quality Assurance**: Consistent application of best practices
- **Learning Acceleration**: Faster understanding of complex concepts
- **Code Review**: AI-assisted code quality validation

#### **Modern Development Practices**
- **AI-First Approach**: Leveraging AI for repetitive tasks
- **Human Oversight**: Maintaining control over architectural decisions
- **Continuous Learning**: Using AI to stay current with best practices
- **Efficiency Focus**: Maximizing development velocity
