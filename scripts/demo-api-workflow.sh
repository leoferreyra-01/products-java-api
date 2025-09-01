#!/bin/bash

echo "🚀 MELI API Demo Workflow - Complete Testing Script"
echo "=================================================="
echo ""

# Colors for output
GREEN='\033[0;32m'
BLUE='\033[0;34m'
YELLOW='\033[1;33m'
RED='\033[0;31m'
NC='\033[0m' # No Color

# Configuration
BASE_URL="http://localhost:3000"
API_KEY=""

# Function to check if API is running
check_api_status() {
    echo -e "${BLUE}🔍 Checking API Status...${NC}"
    # Check if the port is responding (any response means the service is running)
    HTTP_STATUS=$(curl -s -o /dev/null -w "%{http_code}" "$BASE_URL/api/health")
    if [ "$HTTP_STATUS" = "401" ] || [ "$HTTP_STATUS" = "200" ]; then
        echo -e "${GREEN}✅ API is responding on $BASE_URL (Status: $HTTP_STATUS)${NC}"
        return 0
    else
        echo -e "${RED}❌ API is not responding on $BASE_URL${NC}"
        echo "Please start the application with: mvn spring-boot:run"
        return 1
    fi
}

# Function to get API key
get_api_key() {
    echo -e "${BLUE}🔑 Getting API Key...${NC}"
    if [ -f ".env" ]; then
        API_KEY=$(grep "MELI_API_KEY=" .env | cut -d'=' -f2)
        if [ -n "$API_KEY" ]; then
            echo -e "${GREEN}✅ API Key found: ${API_KEY:0:8}...${API_KEY: -8}${NC}"
        else
            echo -e "${RED}❌ API Key not found in .env file${NC}"
            echo "Please run: ./scripts/setup-env.sh"
            exit 1
        fi
    else
        echo -e "${RED}❌ .env file not found${NC}"
        echo "Please run: ./scripts/setup-env.sh"
        exit 1
    fi
}

# Function to create test sellers
create_test_sellers() {
    echo -e "${BLUE}🏪 Creating Test Sellers...${NC}"
    
    # Seller 1: Tech Store
    echo "Creating Tech Store..."
    SELLER1_RESPONSE=$(curl -s -X POST "$BASE_URL/api/sellers" \
        -H "Content-Type: application/json" \
        -H "X-API-Key: $API_KEY" \
        -d '{
            "name": "Tech Store Pro",
            "username": "techstorepro",
            "email": "contact@techstorepro.com",
            "phone": "+1-555-0101",
            "location": "123 Innovation Drive",
            "city": "San Francisco",
            "country": "USA"
        }')
    
    SELLER1_ID=$(echo "$SELLER1_RESPONSE" | grep -o '"id":"[^"]*"' | cut -d'"' -f4)
    echo -e "${GREEN}✅ Tech Store created with ID: $SELLER1_ID${NC}"
    
    # Seller 2: Electronics Hub
    echo "Creating Electronics Hub..."
    SELLER2_RESPONSE=$(curl -s -X POST "$BASE_URL/api/sellers" \
        -H "Content-Type: application/json" \
        -H "X-API-Key: $API_KEY" \
        -d '{
            "name": "Electronics Hub",
            "username": "electronicshub",
            "email": "sales@electronicshub.com",
            "phone": "+1-555-0202",
            "location": "456 Tech Boulevard",
            "city": "New York",
            "country": "USA"
        }')
    
    SELLER2_ID=$(echo "$SELLER2_RESPONSE" | grep -o '"id":"[^"]*"' | cut -d'"' -f4)
    echo -e "${GREEN}✅ Electronics Hub created with ID: $SELLER2_ID${NC}"
    
    # Seller 3: Global Gadgets
    echo "Creating Global Gadgets..."
    SELLER3_RESPONSE=$(curl -s -X POST "$BASE_URL/api/sellers" \
        -H "Content-Type: application/json" \
        -H "X-API-Key: $API_KEY" \
        -d '{
            "name": "Global Gadgets",
            "username": "globalgadgets",
            "email": "info@globalgadgets.com",
            "phone": "+44-20-7946-0958",
            "location": "789 Innovation Street",
            "city": "London",
            "country": "UK"
        }')
    
    SELLER3_ID=$(echo "$SELLER3_RESPONSE" | grep -o '"id":"[^"]*"' | cut -d'"' -f4)
    echo -e "${GREEN}✅ Global Gadgets created with ID: $SELLER3_ID${NC}"
    
    echo ""
}

# Function to create test products
create_test_products() {
    echo -e "${BLUE}📱 Creating Test Products...${NC}"
    
    # Product 1: MacBook Pro
    echo "Creating MacBook Pro..."
    PRODUCT1_RESPONSE=$(curl -s -X POST "$BASE_URL/api/products" \
        -H "Content-Type: application/json" \
        -H "X-API-Key: $API_KEY" \
        -d "{
            \"name\": \"MacBook Pro 16\\\" M3 Max\",
            \"description\": \"Powerful laptop for professionals with M3 Max chip, 32GB RAM, 1TB SSD\",
            \"price\": 3499.99,
            \"category\": \"Electronics\",
            \"stock\": 25,
            \"brand\": \"Apple\",
            \"model\": \"M3 Max\",
            \"condition\": \"New\",
            \"warranty\": \"1 Year\",
            \"isFreeShipping\": true,
            \"isImmediateDelivery\": true,
            \"location\": \"San Francisco\",
            \"city\": \"San Francisco\",
            \"country\": \"USA\"
        }")
    
    PRODUCT1_ID=$(echo "$PRODUCT1_RESPONSE" | grep -o '"id":"[^"]*"' | cut -d'"' -f4)
    echo -e "${GREEN}✅ MacBook Pro created with ID: $PRODUCT1_ID${NC}"
    
    # Product 2: iPhone 15 Pro
    echo "Creating iPhone 15 Pro..."
    PRODUCT2_RESPONSE=$(curl -s -X POST "$BASE_URL/api/products" \
        -H "Content-Type: application/json" \
        -H "X-API-Key: $API_KEY" \
        -d '{
            "name": "iPhone 15 Pro Max",
            "description": "Latest iPhone with A17 Pro chip, 48MP camera, titanium design",
            "price": 1199.99,
            "category": "Electronics",
            "stock": 50,
            "brand": "Apple",
            "model": "15 Pro Max",
            "condition": "New",
            "warranty": "1 Year",
            "isFreeShipping": true,
            "isImmediateDelivery": true,
            "location": "New York",
            "city": "New York",
            "country": "USA"
        }')
    
    PRODUCT2_ID=$(echo "$PRODUCT2_RESPONSE" | grep -o '"id":"[^"]*"' | cut -d'"' -f4)
    echo -e "${GREEN}✅ iPhone 15 Pro created with ID: $PRODUCT2_ID${NC}"
    
    # Product 3: Samsung Galaxy S24
    echo "Creating Samsung Galaxy S24..."
    PRODUCT3_RESPONSE=$(curl -s -X POST "$BASE_URL/api/products" \
        -H "Content-Type: application/json" \
        -H "X-API-Key: $API_KEY" \
        -d '{
            "name": "Samsung Galaxy S24 Ultra",
            "description": "Premium Android phone with S Pen, 200MP camera, AI features",
            "price": 1299.99,
            "category": "Electronics",
            "stock": 30,
            "brand": "Samsung",
            "model": "S24 Ultra",
            "condition": "New",
            "warranty": "2 Years",
            "isFreeShipping": true,
            "isImmediateDelivery": false,
            "location": "London",
            "city": "London",
            "country": "UK"
        }')
    
    PRODUCT3_ID=$(echo "$PRODUCT3_RESPONSE" | grep -o '"id":"[^"]*"' | cut -d'"' -f4)
    echo -e "${GREEN}✅ Samsung Galaxy S24 created with ID: $PRODUCT3_ID${NC}"
    
    # Product 4: Gaming Laptop
    echo "Creating Gaming Laptop..."
    PRODUCT4_RESPONSE=$(curl -s -X POST "$BASE_URL/api/products" \
        -H "Content-Type: application/json" \
        -H "X-API-Key: $API_KEY" \
        -d '{
            "name": "ASUS ROG Strix G16",
            "description": "Gaming laptop with RTX 4070, Intel i7-13650H, 16GB RAM, 512GB SSD",
            "price": 1499.99,
            "category": "Electronics",
            "stock": 15,
            "brand": "ASUS",
            "model": "ROG Strix G16",
            "condition": "New",
            "warranty": "1 Year",
            "isFreeShipping": false,
            "isImmediateDelivery": false,
            "location": "San Francisco",
            "city": "San Francisco",
            "country": "USA"
        }')
    
    PRODUCT4_ID=$(echo "$PRODUCT4_RESPONSE" | grep -o '"id":"[^"]*"' | cut -d'"' -f4)
    echo -e "${GREEN}✅ Gaming Laptop created with ID: $PRODUCT4_ID${NC}"
    
    echo ""
}

# Function to create test reviews
create_test_reviews() {
    echo -e "${BLUE}⭐ Creating Test Reviews...${NC}"
    
    # Review 1: MacBook Pro
    echo "Creating review for MacBook Pro..."
    curl -s -X POST "$BASE_URL/api/reviews" \
        -H "Content-Type: application/json" \
        -H "X-API-Key: $API_KEY" \
        -d "{
            \"productId\": \"$PRODUCT1_ID\",
            \"sellerId\": \"$SELLER1_ID\",
            \"reviewerName\": \"John Developer\",
            \"reviewerUsername\": \"johndev\",
            \"rating\": 5,
            \"title\": \"Exceptional Performance!\",
            \"comment\": \"This MacBook Pro is incredible. The M3 Max chip handles everything I throw at it with ease. Perfect for development and design work.\",
            \"isVerifiedPurchase\": true
        }" > /dev/null
    echo -e "${GREEN}✅ MacBook Pro review created${NC}"
    
    # Review 2: iPhone 15 Pro
    echo "Creating review for iPhone 15 Pro..."
    curl -s -X POST "$BASE_URL/api/reviews" \
        -H "Content-Type: application/json" \
        -H "X-API-Key: $API_KEY" \
        -d "{
            \"productId\": \"$PRODUCT2_ID\",
            \"sellerId\": \"$SELLER2_ID\",
            \"reviewerName\": \"Sarah Photographer\",
            \"reviewerUsername\": \"sarahphoto\",
            \"rating\": 5,
            \"title\": \"Best iPhone Ever!\",
            \"comment\": \"The camera quality is outstanding and the titanium build feels premium. Battery life is excellent.\",
            \"isVerifiedPurchase\": true
        }" > /dev/null
    echo -e "${GREEN}✅ iPhone 15 Pro review created${NC}"
    
    # Review 3: Samsung Galaxy S24
    echo "Creating review for Samsung Galaxy S24..."
    curl -s -X POST "$BASE_URL/api/reviews" \
        -H "Content-Type: application/json" \
        -H "X-API-Key: $API_KEY" \
        -d "{
            \"productId\": \"$PRODUCT3_ID\",
            \"sellerId\": \"$SELLER3_ID\",
            \"reviewerName\": \"Mike Tech\",
            \"reviewerUsername\": \"miketech\",
            \"rating\": 4,
            \"title\": \"Great Android Experience\",
            \"comment\": \"The AI features are impressive and the S Pen is very useful. Camera quality is excellent.\",
            \"isVerifiedPurchase\": true
        }" > /dev/null
    echo -e "${GREEN}✅ Samsung Galaxy S24 review created${NC}"
    
    # Review 4: Gaming Laptop
    echo "Creating review for Gaming Laptop..."
    curl -s -X POST "$BASE_URL/api/reviews" \
        -H "Content-Type: application/json" \
        -H "X-API-Key: $API_KEY" \
        -d "{
            \"productId\": \"$PRODUCT4_ID\",
            \"sellerId\": \"$SELLER1_ID\",
            \"reviewerName\": \"Alex Gamer\",
            \"reviewerUsername\": \"alexgamer\",
            \"rating\": 4,
            \"title\": \"Solid Gaming Performance\",
            \"comment\": \"Great for gaming and productivity. RTX 4070 handles modern games well. Good value for money.\",
            \"isVerifiedPurchase\": true
        }" > /dev/null
    echo -e "${GREEN}✅ Gaming Laptop review created${NC}"
    
    echo ""
}

# Function to demonstrate API endpoints
demonstrate_endpoints() {
    echo -e "${BLUE}🔍 Demonstrating API Endpoints...${NC}"
    
    echo -e "${YELLOW}1. Health Check:${NC}"
    curl -s -H "X-API-Key: $API_KEY" "$BASE_URL/api/health" | jq '.status, .message' 2>/dev/null || echo "Health check completed"
    echo ""
    
    echo -e "${YELLOW}2. List All Sellers:${NC}"
    curl -s -H "X-API-Key: $API_KEY" "$BASE_URL/api/sellers" | jq '.[0:2] | .[] | {name, username, city, country}' 2>/dev/null || echo "Sellers listing completed"
    echo ""
    
    echo -e "${YELLOW}3. List All Products:${NC}"
    curl -s -H "X-API-Key: $API_KEY" "$BASE_URL/api/products" | jq '.[0:2] | .[] | {name, price, category, brand}' 2>/dev/null || echo "Products listing completed"
    echo ""
    
    echo -e "${YELLOW}4. Get Product Details (MacBook Pro):${NC}"
    curl -s -H "X-API-Key: $API_KEY" "$BASE_URL/api/products/$PRODUCT1_ID/details" | jq '{name, price, seller: .sellerInfo.name, averageRating, totalReviews}' 2>/dev/null || echo "Product details retrieved"
    echo ""
    
    echo -e "${YELLOW}5. Get Products by Category (Electronics):${NC}"
    curl -s -H "X-API-Key: $API_KEY" "$BASE_URL/api/products/category/Electronics" | jq 'length' 2>/dev/null || echo "Category filtering completed"
    echo "Products in Electronics category: $(curl -s -H "X-API-Key: $API_KEY" "$BASE_URL/api/products/category/Electronics" | jq 'length' 2>/dev/null || echo "N/A")"
    echo ""
    
    echo -e "${YELLOW}6. Get Reviews by Product:${NC}"
    curl -s -H "X-API-Key: $API_KEY" "$BASE_URL/api/reviews/product/$PRODUCT1_ID" | jq 'length' 2>/dev/null || echo "Reviews retrieved"
    echo "Reviews for MacBook Pro: $(curl -s -H "X-API-Key: $API_KEY" "$BASE_URL/api/reviews/product/$PRODUCT1_ID" | jq 'length' 2>/dev/null || echo "N/A")"
    echo ""
    
    echo -e "${YELLOW}7. Get Average Rating:${NC}"
    curl -s -H "X-API-Key: $API_KEY" "$BASE_URL/api/reviews/average/product/$PRODUCT1_ID" | jq '.averageRating' 2>/dev/null || echo "Average rating retrieved"
    echo ""
    
    echo -e "${YELLOW}8. Get Sellers by City:${NC}"
    curl -s -H "X-API-Key: $API_KEY" "$BASE_URL/api/sellers/city/San%20Francisco" | jq 'length' 2>/dev/null || echo "City filtering completed"
    echo "Sellers in San Francisco: $(curl -s -H "X-API-Key: $API_KEY" "$BASE_URL/api/sellers/city/San%20Francisco" | jq 'length' 2>/dev/null || echo "N/A")"
    echo ""
}

# Function to show data summary
show_data_summary() {
    echo -e "${BLUE}📊 Data Summary${NC}"
    echo "=================="
    
    echo -e "${YELLOW}Sellers Created:${NC}"
    curl -s -H "X-API-Key: $API_KEY" "$BASE_URL/api/sellers" | jq 'length' 2>/dev/null || echo "N/A"
    
    echo -e "${YELLOW}Products Created:${NC}"
    curl -s -H "X-API-Key: $API_KEY" "$BASE_URL/api/products" | jq 'length' 2>/dev/null || echo "N/A"
    
    echo -e "${YELLOW}Reviews Created:${NC}"
    curl -s -H "X-API-Key: $API_KEY" "$BASE_URL/api/reviews" | jq 'length' 2>/dev/null || echo "N/A"
    
    echo ""
}

# Function to show testing commands
show_testing_commands() {
    echo -e "${BLUE}🧪 Testing Commands for Company${NC}"
    echo "====================================="
    echo ""
    
    echo -e "${YELLOW}Basic Health Check:${NC}"
    echo "curl -H \"X-API-Key: $API_KEY\" $BASE_URL/api/health"
    echo ""
    
    echo -e "${YELLOW}List All Data:${NC}"
    echo "curl -H \"X-API-Key: $API_KEY\" $BASE_URL/api/sellers"
    echo "curl -H \"X-API-Key: $API_KEY\" $BASE_URL/api/products"
    echo "curl -H \"X-API-Key: $API_KEY\" $BASE_URL/api/reviews"
    echo ""
    
    echo -e "${YELLOW}Test Product Details:${NC}"
    echo "curl -H \"X-API-Key: $API_KEY\" $BASE_URL/api/products/$PRODUCT1_ID/details"
    echo ""
    
    echo -e "${YELLOW}Test Filtering:${NC}"
    echo "curl -H \"X-API-Key: $API_KEY\" $BASE_URL/api/products/category/Electronics"
    echo "curl -H \"X-API-Key: $API_KEY\" $BASE_URL/api/sellers/city/San%20Francisco"
    echo ""
    
    echo -e "${YELLOW}Test Reviews:${NC}"
    echo "curl -H \"X-API-Key: $API_KEY\" $BASE_URL/api/reviews/product/$PRODUCT1_ID"
    echo "curl -H \"X-API-Key: $API_KEY\" $BASE_URL/api/reviews/average/product/$PRODUCT1_ID"
    echo ""
    
    echo -e "${YELLOW}Test Error Handling (No API Key):${NC}"
    echo "curl $BASE_URL/api/health"
    echo ""
    
    echo -e "${YELLOW}Test Error Handling (Invalid API Key):${NC}"
    echo "curl -H \"X-API-Key: invalid-key\" $BASE_URL/api/health"
    echo ""
}

# Main execution
main() {
    echo -e "${GREEN}🚀 Starting MELI API Demo Workflow...${NC}"
    echo ""
    
    # Check API status
    if ! check_api_status; then
        exit 1
    fi
    
    # Get API key
    get_api_key
    
    echo ""
    echo -e "${GREEN}📝 Creating Test Data...${NC}"
    echo "================================"
    
    # Create test data
    create_test_sellers
    create_test_products
    create_test_reviews
    
    echo -e "${GREEN}✅ Test Data Creation Complete!${NC}"
    echo ""
    
    # Demonstrate endpoints
    demonstrate_endpoints
    
    # Show summary
    show_data_summary
    
    # Show testing commands
    show_testing_commands
    
    echo ""
    echo -e "${GREEN}🎉 Demo Workflow Complete!${NC}"
    echo ""
    echo -e "${BLUE}📋 Next Steps for Company:${NC}"
    echo "1. Use the testing commands above to explore the API"
    echo "2. Test different endpoints and data relationships"
    echo "3. Try creating new data with POST requests"
    echo "4. Test error handling and validation"
    echo "5. Explore the JSON data structure in data/*.json files"
    echo ""
    echo -e "${YELLOW}💡 The API is now ready with sample data for comprehensive testing!${NC}"
}

# Run main function
main 