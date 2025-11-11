#!/bin/bash
# Quick setup script for AWS deployment

set -e

echo "🔧 AWS Deployment Setup for KitaLiveEvent"
echo "=========================================="
echo ""

# Check if AWS CLI is installed
if ! command -v aws &> /dev/null; then
    echo "❌ AWS CLI is not installed."
    echo "   Please install it from: https://aws.amazon.com/cli/"
    exit 1
fi

# Check if EB CLI is installed
if ! command -v eb &> /dev/null; then
    echo "⚠️  Elastic Beanstalk CLI is not installed."
    echo "   Installing via pip..."
    pip install awsebcli || {
        echo "❌ Failed to install EB CLI. Please install manually:"
        echo "   pip install awsebcli"
        exit 1
    }
fi

echo "✅ Prerequisites check passed!"
echo ""

# Initialize Elastic Beanstalk if not already done
if [ ! -f ".elasticbeanstalk/config.yml" ]; then
    echo "📝 Initializing Elastic Beanstalk..."
    echo "   Please select:"
    echo "   - Platform: Java 17"
    echo "   - Region: Choose your preferred region (e.g., us-east-1)"
    echo ""
    eb init -p "Java 17" kitalive-event-app
else
    echo "✅ Elastic Beanstalk already initialized"
fi

echo ""
echo "📋 Next Steps:"
echo "=============="
echo ""
echo "1. Create RDS MySQL database:"
echo "   - Go to AWS RDS Console"
echo "   - Create MySQL db.t3.micro instance"
echo "   - Note the endpoint, username, and password"
echo ""
echo "2. Create Elastic Beanstalk environment:"
echo "   eb create kitalive-event-env --instance-type t3.micro --platform 'Java 17' --single"
echo ""
echo "3. Set environment variables:"
echo "   eb setenv DB_HOST=your-rds-endpoint DB_USERNAME=admin DB_PASSWORD=your-password JWT_SECRET=your-secret"
echo ""
echo "4. Deploy:"
echo "   ./deploy.sh"
echo ""
echo "📖 For detailed instructions, see: AWS_DEPLOYMENT.md"
echo ""

