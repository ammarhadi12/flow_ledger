# Authentication 401 Error Fix Plan

## Problem Summary
The frontend receives 401 Unauthorized when calling GET `/api/auth/me` because:
- SecurityConfig permits all `/api/auth/**` endpoints without authentication
- AuthService.getCurrentUser() expects authenticated user from SecurityContextHolder
- No JWT validation occurs, SecurityContextHolder is empty, service throws exception

## Information Gathered

### Current Auth Endpoints in AuthController:
- `/login` - POST - should be public
- `/refresh` - POST - should be public  
- `/me` - GET - should require authentication
- `/logout` - POST - should require authentication

### SecurityConfig Issue:
```java
.requestMatchers("/api/auth/**").permitAll() // Too permissive
```

### AuthService.getCurrentUser() Logic:
```java
public UserResponse getCurrentUser() {
    Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
    if (authentication != null && authentication.getPrincipal() instanceof UserPrincipal) {
        // ... return user
    }
    throw new RuntimeException("No authenticated user found");
}
```

## Plan

### Step 1: Fix SecurityConfig
**File:** `backend/src/main/java/com/flowledger/config/SecurityConfig.java`
**Action:** Replace `.requestMatchers("/api/auth/**").permitAll()` with specific endpoint permits
```java
.requestMatchers("/api/auth/login", "/api/auth/refresh").permitAll()
```

### Step 2: Verify JWT Filter Integration
**Files to check:** Already reviewed
- JwtAuthenticationFilter.java - properly validates tokens
- JwtUtil.java - generates and validates JWTs correctly
- apiClient.js - sends Bearer token correctly

### Step 3: Test the Fix
**Expected behavior after fix:**
1. Frontend calls `/api/auth/me` with Bearer token
2. SecurityConfig requires authentication for `/me`
3. JwtAuthenticationFilter validates token and sets SecurityContext
4. AuthService.getCurrentUser() finds authentication and returns user
5. Success response to frontend

### Step 4: Additional Considerations
- Check if logout endpoint should be public or require auth (likely require auth)
- Ensure consistent authentication flow across all endpoints
- Verify token validation in JwtUtil.validateToken() handles edge cases

## Dependent Files to Edit
- `backend/src/main/java/com/flowledger/config/SecurityConfig.java`

## Followup Steps
1. Apply the security config fix
2. Restart backend application
3. Test login flow:
   - Login with valid credentials
   - Call `/api/auth/me` with token
   - Verify 200 response with user data
4. Test with invalid/missing token (should return 401)

## Expected Outcome
- `/api/auth/me` endpoint properly requires authentication
- JWT tokens are validated for authenticated endpoints
- Frontend receives correct user data after successful login
