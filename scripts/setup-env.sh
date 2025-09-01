#!/bin/bash

echo "🔐 MELI API Environment Setup"
echo "============================="
echo ""

# Check if .env already exists
if [ -f ".env" ]; then
    echo "⚠️  .env file already exists!"
    echo "Current .env contents:"
    echo "======================"
    cat .env
    echo ""
    read -p "Do you want to overwrite it? (y/N): " -n 1 -r
    echo ""
    if [[ ! $REPLY =~ ^[Yy]$ ]]; then
        echo "Setup cancelled. Keeping existing .env file."
        exit 0
    fi
fi

# Create .env file from template
if [ -f "env.template" ]; then
    echo "📝 Creating .env file from template..."
    cp env.template .env
    echo "✅ .env file created successfully!"
    echo ""
    
    # Generate a secure API key
    GENERATED_API_KEY=$(openssl rand -hex 16)
    echo "🔑 Generated API Key:"
    echo "====================="
    echo "MELI_API_KEY=$GENERATED_API_KEY"
    echo ""
    
    # Update the .env file with the generated API key
    echo "📝 Updating .env file with generated API key..."
    if [[ "$OSTYPE" == "darwin"* ]]; then
        # macOS
        sed -i '' "s/MELI_API_KEY=.*/MELI_API_KEY=$GENERATED_API_KEY/" .env
    else
        # Linux
        sed -i "s/MELI_API_KEY=.*/MELI_API_KEY=$GENERATED_API_KEY/" .env
    fi
    echo "✅ .env file updated with generated API key!"
    echo ""
    
    # Set environment variable for current session
    export MELI_API_KEY=$GENERATED_API_KEY
    echo "🌍 Environment variable set for current session:"
    echo "   export MELI_API_KEY=$GENERATED_API_KEY"
    echo ""
    
    echo "📋 Next Steps:"
    echo "=============="
    echo "1. Your .env file is ready with the generated API key"
    echo "2. The API key is set for this terminal session"
    echo "3. Restart the application to use the new API key"
    echo "4. Use this API key in your X-API-Key header"
    echo ""
    
    echo "🔍 Current Configuration:"
    echo "========================"
    echo "   .env file: $(pwd)/.env"
    echo "   API Key: $GENERATED_API_KEY"
    echo "   Environment Variable: $MELI_API_KEY"
    echo ""
    
    echo "⚠️  Security Notes:"
    echo "=================="
    echo "- .env file is already added to .gitignore"
    echo "- Never commit .env files to version control"
    echo "- Keep your API keys secure and private"
    echo "- Rotate API keys regularly in production"
    echo ""
    
    echo "💡 Quick Test:"
    echo "=============="
    echo "   curl -H \"X-API-Key: $GENERATED_API_KEY\" http://localhost:3000/api/health"
    echo ""
    
else
    echo "❌ Error: env.template file not found!"
    echo "Please ensure env.template exists in the current directory."
    exit 1
fi 