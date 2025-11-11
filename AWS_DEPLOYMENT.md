# AWS Deployment Guide for KitaLiveEvent

## Cost-Effective AWS Services Setup

### Recommended Stack (Lowest Cost):

1. **AWS Elastic Beanstalk** - Free (only pay for EC2)
2. **EC2 t3.micro** - Free tier eligible (750 hours/month for 12 months), then ~$7.50/month
3. **RDS MySQL db.t3.micro** - Free tier eligible (750 hours/month for 12 months), then ~$15/month
4. **Total Cost**: **$0/month for first 12 months**, then **~$22.50/month**

### Alternative (Even Cheaper After Free Tier):

- Use **t2.micro** instead of t3.micro (older generation, slightly cheaper)
- Use **RDS db.t2.micro** (older generation, slightly cheaper)

---

## Prerequisites

1. **AWS Account** - Sign up at https://aws.amazon.com
2. **AWS CLI** - Install from https://aws.amazon.com/cli/
3. **EB CLI** - Install Elastic Beanstalk CLI:
   ```bash
   pip install awsebcli
   ```
4. **Maven** - Already installed (using mvnw wrapper)

---

## Step 1: Create RDS MySQL Database

### Option A: Using AWS Console

1. Go to AWS RDS Console
2. Click "Create database"
3. Choose:
   - **Engine**: MySQL
   - **Version**: MySQL 8.0 (latest)
   - **Template**: Free tier (if eligible) or Dev/Test
   - **DB Instance Class**: db.t3.micro (or db.t2.micro)
   - **Storage**: 20 GB (free tier) or minimum
   - **Database name**: `kitalive_events`
   - **Master username**: `admin` (or your choice)
   - **Master password**: Create a strong password
   - **VPC**: Default VPC
   - **Public access**: Yes (for Elastic Beanstalk access)
   - **Security group**: Create new or use existing
4. Click "Create database"
5. **Wait for database to be available** (5-10 minutes)
6. Note the **Endpoint** (e.g., `kitalive-db.xxxxx.us-east-1.rds.amazonaws.com`)

### Option B: Using AWS CLI

```bash
aws rds create-db-instance \
  --db-instance-identifier kitalive-db \
  --db-instance-class db.t3.micro \
  --engine mysql \
  --master-username admin \
  --master-user-password YourSecurePassword123! \
  --allocated-storage 20 \
  --publicly-accessible \
  --db-name kitalive_events
```

### Configure Security Group

1. Go to RDS → Your Database → Connectivity & Security
2. Click on Security Group
3. Add inbound rule:
   - **Type**: MySQL/Aurora
   - **Port**: 3306
   - **Source**: Your Elastic Beanstalk security group (or 0.0.0.0/0 for testing, then restrict later)

---

## Step 2: Deploy to Elastic Beanstalk

### Initialize Elastic Beanstalk

```bash
cd /Users/impl/KitaLiveEvent
eb init -p "Java 17" -r us-east-1 kitalive-event-app
```

### Create Environment

```bash
eb create kitalive-event-env \
  --instance-type t3.micro \
  --platform "Java 17" \
  --single
```

### Set Environment Variables

```bash
# Set database connection
eb setenv DB_HOST=your-rds-endpoint.region.rds.amazonaws.com \
  DB_PORT=3306 \
  DB_NAME=kitalive_events \
  DB_USERNAME=admin \
  DB_PASSWORD=YourSecurePassword123! \
  JWT_SECRET=your-very-long-and-secure-jwt-secret-key-minimum-256-bits-recommended-512 \
  JWT_EXPIRATION_MS=3600000 \
  SPRING_PROFILES_ACTIVE=prod
```

### Deploy Application

```bash
# Build and deploy
./mvnw clean package
eb deploy
```

---

## Step 3: Verify Deployment

1. Get your application URL:

   ```bash
   eb status
   ```

2. Test the health endpoint:

   ```bash
   curl https://your-app.elasticbeanstalk.com/actuator/health
   ```

3. Test API:
   ```bash
   curl https://your-app.elasticbeanstalk.com/api/v1/events
   ```

---

## Step 4: Update CORS Configuration (If Needed)

If you have a frontend, update `SecurityConfig.java` to allow your frontend domain:

```java
configuration.setAllowedOriginPatterns(List.of("https://your-frontend-domain.com"));
```

---

## Cost Optimization Tips

1. **Use Reserved Instances** - Save up to 75% after free tier expires
2. **Stop RDS when not in use** - For dev/test environments
3. **Use RDS Snapshots** - Backup before stopping
4. **Monitor with CloudWatch** - Free tier includes basic monitoring
5. **Set up billing alerts** - Get notified if costs exceed threshold

---

## Troubleshooting

### Database Connection Issues

- Check security group allows inbound MySQL (port 3306)
- Verify RDS endpoint is correct
- Check database is publicly accessible
- Verify credentials

### Application Won't Start

- Check logs: `eb logs`
- Verify environment variables are set: `eb printenv`
- Check health endpoint: `/actuator/health`

### High Memory Usage

- Adjust JVM options in `.ebextensions/01-environment.config`
- Consider upgrading to t3.small if needed

---

## Useful Commands

```bash
# View logs
eb logs

# SSH into instance
eb ssh

# Check status
eb status

# View environment variables
eb printenv

# Update environment variables
eb setenv KEY=value

# Scale up/down
eb scale 2  # Scale to 2 instances

# Terminate environment (careful!)
eb terminate kitalive-event-env
```

---

## Security Best Practices

1. **Never commit secrets** - Use environment variables
2. **Use AWS Secrets Manager** - For production (costs ~$0.40/month per secret)
3. **Enable HTTPS** - Use Application Load Balancer with SSL certificate
4. **Restrict RDS access** - Only allow Elastic Beanstalk security group
5. **Regular backups** - Enable automated RDS backups
6. **Update regularly** - Keep dependencies and OS updated

---

## Estimated Monthly Costs

### First 12 Months (Free Tier):

- **EC2 t3.micro**: Free (750 hours/month)
- **RDS db.t3.micro**: Free (750 hours/month)
- **Data Transfer**: First 1 GB free, then $0.09/GB
- **Storage**: 20 GB free for RDS
- **Total**: ~$0-5/month (depending on traffic)

### After Free Tier:

- **EC2 t3.micro**: ~$7.50/month
- **RDS db.t3.micro**: ~$15/month
- **Data Transfer**: ~$1-5/month (depending on usage)
- **Storage**: ~$2/month (20 GB)
- **Total**: ~$25-30/month

---

## Next Steps

1. Set up custom domain (optional, costs extra)
2. Configure SSL certificate (free with AWS Certificate Manager)
3. Set up CloudWatch alarms for monitoring
4. Configure automated backups
5. Set up CI/CD pipeline (optional)
