# Quick Start - AWS Deployment

## 🚀 Fastest Way to Deploy

### 1. Install Prerequisites

```bash
# Install AWS CLI
# macOS: brew install awscli
# Or download from: https://aws.amazon.com/cli/

# Install EB CLI
pip install awsebcli

# Configure AWS credentials
aws configure
```

### 2. Run Setup Script

```bash
./setup-aws.sh
```

### 3. Create RDS Database (5 minutes)

- Go to [AWS RDS Console](https://console.aws.amazon.com/rds/)
- Click "Create database"
- Select:
  - **MySQL 8.0**
  - **Free tier** template
  - **db.t3.micro**
  - **Public access: Yes**
  - **Database name**: `kitalive_events`
  - **Username**: `admin`
  - **Password**: (create strong password)
- Click "Create database"
- **Wait 5-10 minutes** for database to be ready
- Note the **Endpoint** (e.g., `kitalive-db.xxxxx.us-east-1.rds.amazonaws.com`)

### 4. Create Elastic Beanstalk Environment

```bash
eb create kitalive-event-env \
  --instance-type t3.micro \
  --platform "Java 17" \
  --single
```

### 5. Set Environment Variables

```bash
eb setenv \
  DB_HOST=your-rds-endpoint.region.rds.amazonaws.com \
  DB_PORT=3306 \
  DB_NAME=kitalive_events \
  DB_USERNAME=admin \
  DB_PASSWORD=YourSecurePassword \
  JWT_SECRET=your-very-long-secret-key-minimum-256-bits \
  JWT_EXPIRATION_MS=3600000 \
  SPRING_PROFILES_ACTIVE=prod
```

### 6. Deploy

```bash
./deploy.sh
```

### 7. Get Your URL

```bash
eb status
# Look for "CNAME" - that's your application URL
```

### 8. Test

```bash
# Health check
curl https://your-app.elasticbeanstalk.com/actuator/health

# Test API
curl https://your-app.elasticbeanstalk.com/api/v1/events
```

## 💰 Cost Estimate

- **First 12 months**: ~$0-5/month (Free tier)
- **After free tier**: ~$25-30/month

## 🔒 Security Note

**Important**: Update RDS security group to only allow access from your Elastic Beanstalk environment after initial setup.

## 📚 Full Documentation

See `AWS_DEPLOYMENT.md` for detailed instructions and troubleshooting.
