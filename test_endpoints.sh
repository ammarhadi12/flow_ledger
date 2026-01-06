#!/bin/bash

# =========================================
# Flow Ledger API Testing Script
# =========================================

BASE_URL="http://localhost:8080/api"

echo "========================================="
echo "Flow Ledger API Testing"
echo "========================================="

# Test 1: Login with Admin User
echo "1. Testing Admin Login..."
ADMIN_RESPONSE=$(curl -s -X POST "$BASE_URL/auth/login" \
  -H "Content-Type: application/json" \
  -d '{"username":"admin_user","password":"password123"}')

ADMIN_TOKEN=$(echo $ADMIN_RESPONSE | grep -o '"token":"[^"]*' | cut -d'"' -f4)
echo "Admin Token: ${ADMIN_TOKEN:0:20}..."

# Test 2: Get Current User Info
echo "2. Testing Current User Info..."
curl -s -X GET "$BASE_URL/auth/me" \
  -H "Authorization: Bearer $ADMIN_TOKEN" \
  | jq '.'

# Test 3: Get All Workflows
echo "3. Testing Get All Workflows..."
curl -s -X GET "$BASE_URL/workflows" \
  -H "Authorization: Bearer $ADMIN_TOKEN" \
  | jq '.'

# Test 4: Get All Tasks
echo "4. Testing Get All Tasks..."
curl -s -X GET "$BASE_URL/tasks" \
  -H "Authorization: Bearer $ADMIN_TOKEN" \
  | jq '.'

# Test 5: Get All Approvals
echo "5. Testing Get All Approvals..."
curl -s -X GET "$BASE_URL/approvals" \
  -H "Authorization: Bearer $ADMIN_TOKEN" \
  | jq '.'

# Test 6: Get Audit Logs
echo "6. Testing Get Audit Logs..."
curl -s -X GET "$BASE_URL/audit-logs" \
  -H "Authorization: Bearer $ADMIN_TOKEN" \
  | jq '.'

echo "========================================="
echo "API Testing Complete!"
echo "========================================="

