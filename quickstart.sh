#!/bin/bash

# Quick Start Script for Commerce App

echo "🚀 Commerce App - Quick Start"
echo "=============================="
echo ""

# Check if Node.js is installed
if ! command -v node &> /dev/null; then
    echo "❌ Node.js is not installed. Please install Node.js 16+ from https://nodejs.org/"
    exit 1
fi

echo "✓ Node.js version: $(node -v)"
echo "✓ npm version: $(npm -v)"
echo ""

# Install frontend dependencies
echo "📦 Installing frontend dependencies..."
cd frontend
npm install
if [ $? -eq 0 ]; then
    echo "✓ Frontend dependencies installed"
else
    echo "❌ Failed to install frontend dependencies"
    exit 1
fi

# Copy env.example to .env if it doesn't exist
if [ ! -f ".env" ]; then
    cp .env.example .env
    echo "✓ Created .env file from template"
fi

cd ..
echo ""

# Build the entire application
echo "🔨 Building backend and frontend..."
./gradlew build
if [ $? -eq 0 ]; then
    echo "✓ Build successful!"
else
    echo "❌ Build failed"
    exit 1
fi

echo ""
echo "✅ Setup complete!"
echo ""
echo "To start development:"
echo "  Backend:  ./gradlew bootRun"
echo "  Frontend: cd frontend && npm start"
echo ""
echo "To run production build:"
echo "  ./gradlew bootRun"
