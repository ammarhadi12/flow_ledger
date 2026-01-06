# FlowLedger Sample Data Documentation

This document provides detailed information about the sample data inserted into the FlowLedger database for testing and demonstration purposes.

## 📊 Data Overview

The sample data creates a realistic workflow management system with:
- **6 Roles**: Admin, Manager, Employee, Supervisor, HR, Finance
- **8 Users**: Various users with different roles and statuses
- **5 Workflows**: Different approval processes
- **10 Workflow Steps**: Multi-step approval processes
- **7 Tasks**: Tasks in various states (Pending, In Progress, Completed, Rejected)
- **5 Requests**: Real-world request scenarios
- **8 Request Steps**: Approval progress tracking
- **3 Approvals**: Sample approval records
- **5 Notifications**: System notifications
- **7 Audit Logs**: Activity tracking
- **3 Attachments**: File attachments for requests
- **3 Comments**: Request discussion comments

## 👥 Users and Roles

### Sample Users

| User ID | Full Name | Email | Role | Status | Password Hash* |
|---------|-----------|--------|------|---------|----------------|
| `b7193c0e-0870-40d6-aec8-34ac0dd061db` | John Admin | john.admin@flowledger.com | Admin | ACTIVE | `$2a$10$rOZ8...` |
| `a1b2c3d4-e5f6-7890-abcd-ef1234567890` | Sarah Manager | sarah.manager@flowledger.com | Manager | ACTIVE | `$2a$10$sP4r...` |
| `c3d4e5f6-a7b8-9012-cdef-123456789012` | Mike Employee | mike.employee@flowledger.com | Employee | ACTIVE | `$2a$10$tB8s...` |
| `d5e6f7a8-b9c0-1234-def0-234567890123` | Lisa Supervisor | lisa.supervisor@flowledger.com | Supervisor | ACTIVE | `$2a$10$9gH2...` |
| `f7a8b9c0-d1e2-3456-ef01-345678901234` | David HR | david.hr@flowledger.com | HR | ACTIVE | `$2a$10$kJ8m...` |
| `a9b0c1d2-e3f4-5678-f012-456789012345` | Emma Finance | emma.finance@flowledger.com | Finance | ACTIVE | `$2a$10$L5kJ...` |
| `b1c2d3e4-f5a6-7890-1234-567890123456` | Tom Employee | tom.employee@flowledger.com | Employee | INACTIVE | `$2a$10$mN5b...` |
| `c3d4e5f6-a7b8-9012-cdef-678901234567` | Alice Manager | alice.manager@flowledger.com | Manager | ACTIVE | `$2a$10$gH2i...` |

*Note: Password hashes are bcrypt encoded. Default password for all users is typically "password123" but you'll need to check your authentication service configuration.

### Role Hierarchy

1. **Admin** - System Administrator with full access
2. **Manager** - Workflow management capabilities
3. **Supervisor** - Approval capabilities for team members
4. **HR** - Human Resources personnel
5. **Finance** - Finance department personnel
6. **Employee** - Regular employee with basic access

## 🔄 Workflows

### 1. Leave Request Workflow
- **ID**: `e1f2a3b4-c5d6-7890-1234-789012345678`
- **Steps**: Supervisor → Manager → HR Processing
- **Purpose**: Standard leave request approval process

### 2. Purchase Request Workflow
- **ID**: `f3a4b5c6-d7e8-9012-2345-890123456789`
- **Steps**: Manager → Finance → Admin (optional)
- **Purpose**: Purchase approval for company expenses

### 3. Expense Report Workflow
- **ID**: `a5b6c7d8-e9f0-1234-3456-901234567890`
- **Steps**: Supervisor → Finance Processing
- **Purpose**: Monthly expense report approval

### 4. Project Approval Workflow
- **ID**: `b7c8d9e0-f1a2-2345-4567-012345678901`
- **Status**: INACTIVE
- **Purpose**: New project proposal approval (currently inactive)

### 5. Training Request Workflow
- **ID**: `d9e0f1a2-b3c4-3456-5678-123456789012`
- **Steps**: Manager → HR Review
- **Purpose**: Employee training request approval

## 📋 Sample Requests

### 1. Annual Leave Request
- **ID**: `r1s2t3u4-v5w6-7890-1234-890123456789`
- **Title**: "Annual Leave Request"
- **Description**: "Requesting 10 days annual leave for summer vacation"
- **Requested By**: Mike Employee
- **Status**: IN_PROGRESS
- **Progress**: Supervisor approved, waiting for manager

### 2. Office Chairs Purchase
- **ID**: `r2s3t4u5-w6x7-9012-2345-901234567890`
- **Title**: "Office Chairs Purchase"
- **Description**: "Need to purchase ergonomic office chairs for the team"
- **Requested By**: Lisa Supervisor
- **Status**: SUBMITTED
- **Progress**: Manager approved, waiting for finance

### 3. March Expenses Report
- **ID**: `r3s4t5u6-x7y8-1234-3456-012345678901`
- **Title**: "March Expenses Report"
- **Description**: "Monthly expense report for March 2024"
- **Requested By**: David HR
- **Status**: DRAFT
- **Progress**: Not yet submitted

### 4. Sick Leave Request
- **ID**: `r4s5t6u7-y8z9-2345-4567-123456789012`
- **Title**: "Sick Leave Request"
- **Description**: "Medical leave for 3 days due to flu"
- **Requested By**: Emma Finance
- **Status**: APPROVED
- **Progress**: Fully approved through all steps

### 5. Training Request - Excel Advanced
- **ID**: `r5s6t7u8-z9a0-3456-5678-234567890123`
- **Title**: "Training Request - Excel Advanced"
- **Description**: "Request to attend Excel advanced training course"
- **Requested By**: Tom Employee
- **Status**: IN_PROGRESS
- **Progress**: Manager approval pending

## 🔔 Notifications

| User | Message | Read Status |
|------|---------|-------------|
| Mike Employee | "Your annual leave request has been approved by your supervisor" | Unread |
| Sarah Manager | "New leave request requires your approval" | Unread |
| Lisa Supervisor | "Office chairs purchase request has been submitted" | Read |
| Emma Finance | "Your training request is pending manager approval" | Unread |
| Tom Employee | "Your expense report draft has been created" | Read |

## 📝 Audit Logs

### Recent Activities
1. **User Creation**: Mike Employee's annual leave request created
2. **Approval**: Lisa Supervisor approved leave request
3. **Submission**: Office chairs purchase request submitted
4. **Login**: John Admin logged into system
5. **Workflow Update**: Leave request workflow updated
6. **Status Change**: Task status changed from Pending to In Progress
7. **Approval Recording**: Maternity leave approval recorded

## 🔗 Relationships

### User-Role Relationships
- **John Admin** → Admin role
- **Sarah Manager** → Manager role
- **Mike Employee** → Employee role
- **Lisa Supervisor** → Supervisor role
- **David HR** → HR role
- **Emma Finance** → Finance role
- **Tom Employee** → Employee role
- **Alice Manager** → Manager role

### Workflow-Step Relationships
- Each workflow contains multiple steps
- Steps are ordered sequentially
- Each step is assigned to a specific role
- Mandatory steps must be completed before proceeding

### Request-Approval Flow
1. User creates a request
2. Request goes through workflow steps
3. Assigned users receive notifications
4. Approvals are recorded
5. Audit trail is maintained

## 🧪 Testing Scenarios

### Test Different User Roles
```bash
# Login as Admin (full access)
Username: John Admin
Password: [check your auth config]

# Login as Manager (workflow management)
Username: Sarah Manager
Password: [check your auth config]

# Login as Employee (basic access)
Username: Mike Employee
Password: [check your auth config]
```

### Test Different Request States
- **DRAFT**: March Expenses Report (can be edited)
- **SUBMITTED**: Office Chairs Purchase (awaiting approval)
- **IN_PROGRESS**: Annual Leave Request & Training Request
- **APPROVED**: Sick Leave Request (fully processed)
- **REJECTED**: Some tasks show rejection scenarios

### Test Workflow Progression
1. Create a new request
2. Submit for approval
3. Approve/reject at each step
4. Monitor notifications
5. Check audit logs

## 🔧 Customizing Sample Data

### Adding New Users
```sql
-- Add new user
INSERT INTO `users` (`user_id`, `full_name`, `email`, `password_hash`, `status`) 
VALUES ('new-uuid-here', 'New User', 'new.user@flowledger.com', 'hashed_password', 'ACTIVE');

-- Assign role
INSERT INTO `user_roles` (`user_id`, `role_id`) 
VALUES ('new-uuid-here', 'role-uuid-here');
```

### Adding New Workflows
```sql
-- Create workflow
INSERT INTO `workflows` (`workflow_id`, `workflow_name`, `description`, `created_by`)
VALUES ('new-workflow-uuid', 'New Workflow', 'Description here', 'user-uuid');

-- Add steps
INSERT INTO `workflow_steps` (`step_id`, `workflow_id`, `step_order`, `step_name`, `approver_role_id`)
VALUES ('step-uuid', 'new-workflow-uuid', 1, 'Step Name', 'role-uuid');
```

### Modifying Request States
```sql
-- Update request status
UPDATE requests SET status = 'APPROVED' WHERE request_id = 'request-uuid';

-- Add approval record
INSERT INTO approvals (task_id, approval_status, approved_at, comments, approved_by)
VALUES (1, 'Approved', NOW(), 'Approved comments', 'user-uuid');
```

## 🚨 Important Notes

### Security
- **Default passwords**: Change default passwords in production
- **User roles**: Verify role-based access control is working
- **Data sanitization**: Ensure proper input validation

### Performance
- **Large datasets**: For performance testing, consider inserting more data
- **Index optimization**: Monitor query performance with larger datasets
- **Connection pooling**: Configure appropriate database connections

### Customization
- **Business rules**: Adapt workflows to your organization's processes
- **User preferences**: Modify notification settings as needed
- **Integration**: Ensure data format matches your integration requirements

## 🔍 Data Verification Queries

### Check Data Integrity
```sql
-- Verify user-role assignments
SELECT u.full_name, r.role_name 
FROM users u 
JOIN user_roles ur ON u.user_id = ur.user_id 
JOIN roles r ON ur.role_id = r.role_id;

-- Check workflow step consistency
SELECT w.workflow_name, ws.step_name, r.role_name 
FROM workflows w 
JOIN workflow_steps ws ON w.workflow_id = ws.workflow_id 
JOIN roles r ON ws.approver_role_id = r.role_id 
ORDER BY w.workflow_name, ws.step_order;

-- Verify request progress
SELECT r.title, r.status, rs.decision 
FROM requests r 
LEFT JOIN request_steps rs ON r.request_id = rs.request_id;
```

### Performance Monitoring
```sql
-- Check table sizes
SELECT 
    table_name,
    table_rows,
    ROUND(((data_length + index_length) / 1024 / 1024), 2) AS 'Size (MB)'
FROM information_schema.TABLES 
WHERE table_schema = 'flow_ledger';

-- Monitor recent activities
SELECT * FROM audit_logs 
WHERE performed_at >= DATE_SUB(NOW(), INTERVAL 7 DAY)
ORDER BY performed_at DESC;
```

This sample data provides a comprehensive foundation for testing and demonstrating the FlowLedger workflow management system. It covers various user roles, workflow scenarios, and business processes commonly found in organizations.
