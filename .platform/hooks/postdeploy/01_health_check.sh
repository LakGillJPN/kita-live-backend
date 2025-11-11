#!/bin/bash
# Health check script - runs after deployment
echo "Running post-deployment health check..."
sleep 10
curl -f http://localhost:5000/actuator/health || exit 1
echo "Health check passed!"

