#!/bin/bash

echo "🔑 MELI API Key Information"
echo "==========================="
echo ""

# Colors for output
GREEN='\033[0;32m'
BLUE='\033[0;34m'
YELLOW='\033[1;33m'
RED='\033[0;31m'
NC='\033[0m' # No Color

# Check if .env file exists
if [ -f ".env" ]; then
    echo -e "${GREEN}✅ .env file found${NC}"
    
    # Extract API key from .env file
    if grep -q "MELI_API_KEY=" .env; then
        API_KEY=$(grep "MELI_API_KEY=" .env | cut -d'=' -f2)
        echo -e "${BLUE}🔑 Current API Key:${NC} $API_KEY"
        echo ""
        
        echo -e "${BLUE}📋 Usage Examples:${NC}"
        echo "=================="
        echo ""
        
        echo -e "${YELLOW}1. Health Check:${NC}"
        echo "   curl -H \"X-API-Key: $API_KEY\" http://localhost:3000/api/health"
        echo ""
        
        echo -e "${YELLOW}2. Get All Products:${NC}"
        echo "   curl -H \"X-API-Key: $API_KEY\" http://localhost:3000/api/products"
        echo ""
        
        echo -e "${YELLOW}3. Get All Sellers:${NC}"
        echo "   curl -H \"X-API-Key: $API_KEY\" http://localhost:3000/api/sellers"
        echo ""
        
        echo -e "${YELLOW}4. Create a Product:${NC}"
        echo "   curl -X POST -H \"X-API-Key: $API_KEY\" -H \"Content-Type: application/json\" \\"
        echo "        -d '{\"name\":\"Test Product\",\"description\":\"Test Description\",\"price\":99.99,\"category\":\"Test\",\"stock\":10}' \\"
        echo "        http://localhost:3000/api/products"
        echo ""
        
        echo -e "${BLUE}🌍 Environment Variable:${NC}"
        echo "========================"
        if [ -n "$MELI_API_KEY" ]; then
            echo -e "${GREEN}✅ MELI_API_KEY is set: $MELI_API_KEY${NC}"
        else
            echo -e "${RED}❌ MELI_API_KEY is not set in current session${NC}"
            echo "   To set it: export MELI_API_KEY=$API_KEY"
        fi
        echo ""
        
        echo -e "${BLUE}🔧 Quick Test:${NC}"
        echo "================"
        echo "   Test if the API key works:"
        echo "   curl -s -w \"HTTP Status: %{http_code}\n\" -H \"X-API-Key: $API_KEY\" http://localhost:3000/api/health"
        
    else
        echo -e "${RED}❌ MELI_API_KEY not found in .env file${NC}"
    fi
    
else
    echo -e "${RED}❌ .env file not found${NC}"
    echo ""
    echo -e "${YELLOW}💡 To create .env file:${NC}"
    echo "   ./scripts/setup-env.sh"
    echo ""
    echo -e "${YELLOW}💡 Or manually:${NC}"
    echo "   cp env.template .env"
    echo "   # Edit .env and set your MELI_API_KEY"
fi

echo ""
echo -e "${BLUE}📚 Documentation:${NC}"
echo "   See ENVIRONMENT.md for detailed setup instructions" 