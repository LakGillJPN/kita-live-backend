#!/bin/bash
# Deployment script for AWS Elastic Beanstalk

set -e

echo "🚀 Starting deployment to AWS Elastic Beanstalk..."

# Build the application
echo "📦 Building application..."
./mvnw clean package -DskipTests

# Check if JAR was created
if [ ! -f "target/KitaLiveEvent-0.0.1-SNAPSHOT.jar" ]; then
    echo "❌ Error: JAR file not found. Build failed."
    exit 1
fi

echo "✅ Build successful!"

# Deploy to Elastic Beanstalk
echo "☁️  Deploying to AWS Elastic Beanstalk..."
eb deploy

echo "✅ Deployment complete!"
echo "🌐 Check your application status with: eb status"
echo "📊 View logs with: eb logs"

