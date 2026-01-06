# FlowLedger Database Schema Fixes Plan

## Current Issues Analysis

### 1. Database Schema vs Java Entities Mismatch
- **Database**: Uses `user_id INT AUTO_INCREMENT` with foreign key constraints
- **Java**: Uses `Long userId` with `@GeneratedValue(strategy = GenerationType.IDENTITY)`
- **Issue**: Hibernate can't alter column types due to foreign key constraints
- **Error**: "Field 'user_id' doesn't have a default value"

### 2. JWT Security Issue
- **Current Secret**: "mySecretKey123456789012345678901234567890" (320 bits)
- **Required**: Minimum 512 bits for HS512 algorithm
- **Error**: "WeakKeyException: The signing key's size is 328 bits which is not secure enough"

### 3. Missing Tables in Schema
- Database schema missing: `Request`, `RequestStep`, `RequestComment`, `RequestAttachment`, `Notification`, `UserRole`
- Java entities expect these tables but they don't exist

## Fix Plan

### Phase 1: Fix JWT Security (Critical - Immediate)
1. Update `application.properties` JWT secret to be at least 512 bits
2. Verify JWT token generation works with new secret

### Phase 2: Database Schema Reconstruction
1. **Drop existing problematic tables** to remove foreign key conflicts
2. **Create new comprehensive schema** matching Java entities exactly
3. **Add all missing tables** (Request, RequestStep, etc.)
4. **Ensure proper foreign key relationships**

### Phase 3: Entity Verification
1. Review all Java entities for proper JPA annotations
2. Fix any `@Column` mismatches with database schema
3. Ensure all entities have proper `@GeneratedValue` strategies

### Phase 4: Testing
1. Run tests to verify fixes work
2. Check for any remaining compilation errors
3. Validate database operations

## Implementation Steps

### Step 1: Update JWT Secret
```properties
# In application.properties
jwt.secret=YourSuperSecretKeyThatIsAtLeast64CharactersLongAndSecure!
```

### Step 2: Drop Problematic Tables
```sql
-- Drop tables with foreign key constraints first
DROP TABLE IF EXISTS approvals;
DROP TABLE IF EXISTS workflow_tasks;
DROP TABLE IF EXISTS workflows;
DROP TABLE IF EXISTS users;
DROP TABLE IF EXISTS roles;
```

### Step 3: Create New Schema
- Create comprehensive schema matching Java entities
- Include all tables: roles, users, user_roles, workflows, workflow_steps, workflow_tasks, approvals, requests, request_steps, request_comments, request_attachments, notifications, audit_logs
- Proper foreign key relationships with CASCADE options

### Step 4: Update Entities (if needed)
- Ensure @Column names match database schema
- Verify @GeneratedValue strategies
- Fix any type mismatches

## Expected Outcome
- All tests pass without foreign key constraint violations
- JWT token generation works with secure key
- Database operations function correctly
- No compilation errors

## Risk Assessment
- **Low Risk**: JWT fix (just configuration change)
- **Medium Risk**: Schema reconstruction (requires data migration if production)
- **Low Risk**: Entity fixes (minor annotations updates)

## Testing Strategy
1. Run Maven test suite
2. Verify each test individually
3. Check database operations
4. Validate JWT functionality
