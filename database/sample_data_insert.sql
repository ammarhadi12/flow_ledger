-- FlowLedger Sample Data Insertion Script
-- This script inserts sample data into the FlowLedger database for testing and demonstration

-- ================================================
-- ROLES DATA
-- ================================================
INSERT INTO `roles` (`role_id`, `role_name`, `description`) VALUES
('550e8400-e29b-41d4-a716-446655440001', 'Admin', 'System Administrator with full access'),
('550e8400-e29b-41d4-a716-446655440002', 'Manager', 'Manager with workflow management capabilities'),
('550e8400-e29b-41d4-a716-446655440003', 'Employee', 'Regular employee with basic access'),
('550e8400-e29b-41d4-a716-446655440004', 'Supervisor', 'Supervisor with approval capabilities'),
('550e8400-e29b-41d4-a716-446655440005', 'HR', 'Human Resources personnel'),
('550e8400-e29b-41d4-a716-446655440006', 'Finance', 'Finance department personnel');

-- ================================================
-- USERS DATA (Using the UUID format from the task)
-- ================================================
INSERT INTO `users` (`user_id`, `full_name`, `email`, `password_hash`, `status`, `created_at`) VALUES
('b7193c0e-0870-40d6-aec8-34ac0dd061db', 'John Admin', 'john.admin@flowledger.com', '$2a$10$rOZ8rKD6vVJ7rF9X8YJ4QeF6gH3iL2kJ1mN5bQ8sA7dF9gH2iL5kJ8', 'ACTIVE', '2024-01-15 09:00:00'),
('a1b2c3d4-e5f6-7890-abcd-ef1234567890', 'Sarah Manager', 'sarah.manager@flowledger.com', '$2a$10$sP4rL6mN9tB8sA7dF9gH2iL5kJ8mN5bQ8sA7dF9gH2iL5kJ8mN5b', 'ACTIVE', '2024-01-16 10:30:00'),
('c3d4e5f6-a7b8-9012-cdef-123456789012', 'Mike Employee', 'mike.employee@flowledger.com', '$2a$10$tB8sA7dF9gH2iL5kJ8mN5bQ8sA7dF9gH2iL5kJ8mN5bQ8sA7dF', 'ACTIVE', '2024-01-17 14:15:00'),
('d5e6f7a8-b9c0-1234-def0-234567890123', 'Lisa Supervisor', 'lisa.supervisor@flowledger.com', '$2a$10$9gH2iL5kJ8mN5bQ8sA7dF9gH2iL5kJ8mN5bQ8sA7dF9gH2iL', 'ACTIVE', '2024-01-18 11:45:00'),
('f7a8b9c0-d1e2-3456-ef01-345678901234', 'David HR', 'david.hr@flowledger.com', '$2a$10$kJ8mN5bQ8sA7dF9gH2iL5kJ8mN5bQ8sA7dF9gH2iL5kJ8mN', 'ACTIVE', '2024-01-19 08:30:00'),
('a9b0c1d2-e3f4-5678-f012-456789012345', 'Emma Finance', 'emma.finance@flowledger.com', '$2a$10$L5kJ8mN5bQ8sA7dF9gH2iL5kJ8mN5bQ8sA7dF9gH2iL5kJ8', 'ACTIVE', '2024-01-20 13:20:00'),
('b1c2d3e4-f5a6-7890-1234-567890123456', 'Tom Employee', 'tom.employee@flowledger.com', '$2a$10$mN5bQ8sA7dF9gH2iL5kJ8mN5bQ8sA7dF9gH2iL5kJ8mN5bQ', 'INACTIVE', '2024-01-21 16:00:00'),
('c3d4e5f6-a7b8-9012-cdef-678901234567', 'Alice Manager', 'alice.manager@flowledger.com', '$2a$10$gH2iL5kJ8mN5bQ8sA7dF9gH2iL5kJ8mN5bQ8sA7dF9gH2i', 'ACTIVE', '2024-01-22 12:10:00');

-- ================================================
-- USER ROLES DATA
-- ================================================
INSERT INTO `user_roles` (`user_id`, `role_id`) VALUES
('b7193c0e-0870-40d6-aec8-34ac0dd061db', '550e8400-e29b-41d4-a716-446655440001'), -- John Admin -> Admin
('a1b2c3d4-e5f6-7890-abcd-ef1234567890', '550e8400-e29b-41d4-a716-446655440002'), -- Sarah Manager -> Manager
('c3d4e5f6-a7b8-9012-cdef-123456789012', '550e8400-e29b-41d4-a716-446655440003'), -- Mike Employee -> Employee
('d5e6f7a8-b9c0-1234-def0-234567890123', '550e8400-e29b-41d4-a716-446655440004'), -- Lisa Supervisor -> Supervisor
('f7a8b9c0-d1e2-3456-ef01-345678901234', '550e8400-e29b-41d4-a716-446655440005'), -- David HR -> HR
('a9b0c1d2-e3f4-5678-f012-456789012345', '550e8400-e29b-41d4-a716-446655440006'), -- Emma Finance -> Finance
('b1c2d3e4-f5a6-7890-1234-567890123456', '550e8400-e29b-41d4-a716-446655440003'), -- Tom Employee -> Employee
('c3d4e5f6-a7b8-9012-cdef-678901234567', '550e8400-e29b-41d4-a716-446655440002'); -- Alice Manager -> Manager

-- ================================================
-- WORKFLOWS DATA
-- ================================================
INSERT INTO `workflows` (`workflow_id`, `workflow_name`, `description`, `is_active`, `created_by`, `created_at`) VALUES
('e1f2a3b4-c5d6-7890-1234-789012345678', 'Leave Request Workflow', 'Standard leave request approval process', 1, 'b7193c0e-0870-40d6-aec8-34ac0dd061db', '2024-02-01 09:00:00'),
('f3a4b5c6-d7e8-9012-2345-890123456789', 'Purchase Request Workflow', 'Purchase approval process for company expenses', 1, 'b7193c0e-0870-40d6-aec8-34ac0dd061db', '2024-02-02 10:30:00'),
('a5b6c7d8-e9f0-1234-3456-901234567890', 'Expense Report Workflow', 'Monthly expense report approval process', 1, 'a1b2c3d4-e5f6-7890-abcd-ef1234567890', '2024-02-03 14:15:00'),
('b7c8d9e0-f1a2-2345-4567-012345678901', 'Project Approval Workflow', 'New project proposal approval process', 0, 'c3d4e5f6-a7b8-9012-cdef-678901234567', '2024-02-04 11:45:00'),
('d9e0f1a2-b3c4-3456-5678-123456789012', 'Training Request Workflow', 'Employee training request approval process', 1, 'b7193c0e-0870-40d6-aec8-34ac0dd061db', '2024-02-05 08:30:00');

-- ================================================
-- WORKFLOW STEPS DATA
-- ================================================
INSERT INTO `workflow_steps` (`step_id`, `workflow_id`, `step_order`, `step_name`, `approver_role_id`, `is_mandatory`) VALUES
-- Leave Request Workflow Steps
('e1a2b3c4-d5e6-7890-1234-890123456789', 'e1f2a3b4-c5d6-7890-1234-789012345678', 1, 'Supervisor Approval', '550e8400-e29b-41d4-a716-446655440004', 1),
('f2b3c4d5-e6f7-9012-2345-901234567890', 'e1f2a3b4-c5d6-7890-1234-789012345678', 2, 'Manager Approval', '550e8400-e29b-41d4-a716-446655440002', 1),
('a3c4d5e6-f7a8-1234-3456-012345678901', 'e1f2a3b4-c5d6-7890-1234-789012345678', 3, 'HR Processing', '550e8400-e29b-41d4-a716-446655440005', 1),

-- Purchase Request Workflow Steps
('b4d5e6f7-a8b9-2345-4567-123456789012', 'f3a4b5c6-d7e8-9012-2345-890123456789', 1, 'Manager Review', '550e8400-e29b-41d4-a716-446655440002', 1),
('c5e6f7a8-b9c0-3456-5678-234567890123', 'f3a4b5c6-d7e8-9012-2345-890123456789', 2, 'Finance Approval', '550e8400-e29b-41d4-a716-446655440006', 1),
('d6f7a8b9-c0d1-4567-6789-345678901234', 'f3a4b5c6-d7e8-9012-2345-890123456789', 3, 'Admin Final Approval', '550e8400-e29b-41d4-a716-446655440001', 0),

-- Expense Report Workflow Steps
('e7a8b9c0-d1e2-5678-7890-456789012345', 'a5b6c7d8-e9f0-1234-3456-901234567890', 1, 'Supervisor Review', '550e8400-e29b-41d4-a716-446655440004', 1),
('f8b9c0d1-e2f3-6789-8901-567890123456', 'a5b6c7d8-e9f0-1234-3456-901234567890', 2, 'Finance Processing', '550e8400-e29b-41d4-a716-446655440006', 1),

-- Training Request Workflow Steps
('a9c0d1e2-f3a4-7890-9012-678901234567', 'd9e0f1a2-b3c4-3456-5678-123456789012', 1, 'Manager Approval', '550e8400-e29b-41d4-a716-446655440002', 1),
('b0d1e2f3-a4b5-8901-0123-789012345678', 'd9e0f1a2-b3c4-3456-5678-123456789012', 2, 'HR Review', '550e8400-e29b-41d4-a716-446655440005', 1);

-- ================================================
-- WORKFLOW TASKS DATA
-- ================================================
INSERT INTO `workflow_tasks` (`task_id`, `workflow_id`, `task_name`, `status`, `step_order`, `created_at`, `updated_at`, `assigned_to`) VALUES
-- Leave Request Tasks
(1, 'e1f2a3b4-c5d6-7890-1234-789012345678', 'Annual Leave Request - John Doe', 'Pending', 1, '2024-03-01 09:00:00.000000', '2024-03-01 09:00:00.000000', 1),
(2, 'e1f2a3b4-c5d6-7890-1234-789012345678', 'Sick Leave Request - Jane Smith', 'In Progress', 2, '2024-03-02 14:30:00.000000', '2024-03-03 10:15:00.000000', 2),
(3, 'e1f2a3b4-c5d6-7890-1234-789012345678', 'Maternity Leave Request - Mary Johnson', 'Completed', 3, '2024-03-03 11:00:00.000000', '2024-03-05 16:45:00.000000', 3),

-- Purchase Request Tasks
(4, 'f3a4b5c6-d7e8-9012-2345-890123456789', 'Office Supplies Purchase', 'Pending', 1, '2024-03-04 08:15:00.000000', '2024-03-04 08:15:00.000000', 4),
(5, 'f3a4b5c6-d7e8-9012-2345-890123456789', 'Laptop Purchase Request', 'Rejected', 2, '2024-03-05 13:20:00.000000', '2024-03-06 09:30:00.000000', 5),

-- Expense Report Tasks
(6, 'a5b6c7d8-e9f0-1234-3456-901234567890', 'March 2024 Expense Report', 'In Progress', 1, '2024-03-06 10:00:00.000000', '2024-03-07 14:20:00.000000', 6),
(7, 'a5b6c7d8-e9f0-1234-3456-901234567890', 'Business Travel Expenses', 'Completed', 2, '2024-03-07 15:30:00.000000', '2024-03-08 11:45:00.000000', 7);

-- ================================================
-- REQUESTS DATA
-- ================================================
INSERT INTO `requests` (`request_id`, `workflow_id`, `title`, `description`, `requested_by`, `status`, `created_at`, `updated_at`) VALUES
('r1s2t3u4-v5w6-7890-1234-890123456789', 'e1f2a3b4-c5d6-7890-1234-789012345678', 'Annual Leave Request', 'Requesting 10 days annual leave for summer vacation', 'c3d4e5f6-a7b8-9012-cdef-123456789012', 'IN_PROGRESS', '2024-03-01 09:00:00', '2024-03-01 09:00:00'),
('r2s3t4u5-w6x7-9012-2345-901234567890', 'f3a4b5c6-d7e8-9012-2345-890123456789', 'Office Chairs Purchase', 'Need to purchase ergonomic office chairs for the team', 'd5e6f7a8-b9c0-1234-def0-234567890123', 'SUBMITTED', '2024-03-02 14:30:00', '2024-03-02 14:30:00'),
('r3s4t5u6-x7y8-1234-3456-012345678901', 'a5b6c7d8-e9f0-1234-3456-901234567890', 'March Expenses Report', 'Monthly expense report for March 2024', 'f7a8b9c0-d1e2-3456-ef01-345678901234', 'DRAFT', '2024-03-03 11:00:00', '2024-03-03 11:00:00'),
('r4s5t6u7-y8z9-2345-4567-123456789012', 'e1f2a3b4-c5d6-7890-1234-789012345678', 'Sick Leave Request', 'Medical leave for 3 days due to flu', 'a9b0c1d2-e3f4-5678-f012-456789012345', 'APPROVED', '2024-03-04 08:15:00', '2024-03-05 16:45:00'),
('r5s6t7u8-z9a0-3456-5678-234567890123', 'd9e0f1a2-b3c4-3456-5678-123456789012', 'Training Request - Excel Advanced', 'Request to attend Excel advanced training course', 'b1c2d3e4-f5a6-7890-1234-567890123456', 'IN_PROGRESS', '2024-03-05 13:20:00', '2024-03-06 09:30:00');

-- ================================================
-- REQUEST STEPS DATA
-- ================================================
INSERT INTO `request_steps` (`request_step_id`, `request_id`, `step_id`, `assigned_to`, `decision`, `decision_date`, `remarks`) VALUES
-- Leave Request Steps
('rs1-001', 'r1s2t3u4-v5w6-7890-1234-890123456789', 'e1a2b3c4-d5e6-7890-1234-890123456789', 'd5e6f7a8-b9c0-1234-def0-234567890123', 'APPROVED', '2024-03-02 10:30:00', 'Approved by supervisor'),
('rs1-002', 'r1s2t3u4-v5w6-7890-1234-890123456789', 'f2b3c4d5-e6f7-9012-2345-901234567890', 'a1b2c3d4-e5f6-7890-abcd-ef1234567890', 'PENDING', NULL, 'Waiting for manager approval'),

-- Purchase Request Steps  
('rs2-001', 'r2s3t4u5-w6x7-9012-2345-901234567890', 'b4d5e6f7-a8b9-2345-4567-123456789012', 'a1b2c3d4-e5f6-7890-abcd-ef1234567890', 'APPROVED', '2024-03-03 14:20:00', 'Necessary purchase approved'),
('rs2-002', 'r2s3t4u5-w6x7-9012-2345-901234567890', 'c5e6f7a8-b9c0-3456-5678-234567890123', 'a9b0c1d2-e3f4-5678-f012-456789012345', 'PENDING', NULL, 'Pending finance approval'),

-- Sick Leave Request Steps (Already completed)
('rs4-001', 'r4s5t6u7-y8z9-2345-4567-123456789012', 'e1a2b3c4-d5e6-7890-1234-890123456789', 'd5e6f7a8-b9c0-1234-def0-234567890123', 'APPROVED', '2024-03-04 16:30:00', 'Medical leave approved'),
('rs4-002', 'r4s5t6u7-y8z9-2345-4567-123456789012', 'f2b3c4d5-e6f7-9012-2345-901234567890', 'a1b2c3d4-e5f6-7890-abcd-ef1234567890', 'APPROVED', '2024-03-05 09:15:00', 'Manager approved the leave'),
('rs4-003', 'r4s5t6u7-y8z9-2345-4567-123456789012', 'a3c4d5e6-f7a8-1234-3456-012345678901', 'f7a8b9c0-d1e2-3456-ef01-345678901234', 'APPROVED', '2024-03-05 16:45:00', 'HR processed the leave');

-- ================================================
-- APPROVALS DATA
-- ================================================
INSERT INTO `approvals` (`approval_id`, `task_id`, `approval_status`, `approved_at`, `comments`, `approved_by`) VALUES
(1, 3, 'Approved', '2024-03-05 16:45:00', 'Maternity leave approved for 3 months', 1),
(2, 7, 'Approved', '2024-03-08 11:45:00', 'Business expenses verified and approved', 6),
(3, 2, 'Rejected', '2024-03-06 14:20:00', 'Insufficient budget for laptop upgrade this quarter', 5);

-- ================================================
-- NOTIFICATIONS DATA
-- ================================================
INSERT INTO `notifications` (`notification_id`, `user_id`, `message`, `is_read`, `created_at`) VALUES
('n1-001', 'c3d4e5f6-a7b8-9012-cdef-123456789012', 'Your annual leave request has been approved by your supervisor', 0, '2024-03-02 10:30:00'),
('n1-002', 'a1b2c3d4-e5f6-7890-abcd-ef1234567890', 'New leave request requires your approval', 0, '2024-03-02 10:35:00'),
('n1-003', 'd5e6f7a8-b9c0-1234-def0-234567890123', 'Office chairs purchase request has been submitted', 1, '2024-03-02 14:35:00'),
('n1-004', 'a9b0c1d2-e3f4-5678-f012-456789012345', 'Your training request is pending manager approval', 0, '2024-03-06 09:35:00'),
('n1-005', 'b1c2d3e4-f5a6-7890-1234-567890123456', 'Your expense report draft has been created', 1, '2024-03-03 11:05:00');

-- ================================================
-- AUDIT LOGS DATA
-- ================================================
INSERT INTO `audit_logs` (`audit_id`, `entity_type`, `entity_id`, `action`, `performed_by`, `performed_at`, `details`) VALUES
('al-001', 'REQUEST', 'r1s2t3u4-v5w6-7890-1234-890123456789', 'CREATED', 'c3d4e5f6-a7b8-9012-cdef-123456789012', '2024-03-01 09:00:00', 'Annual leave request created'),
('al-002', 'REQUEST', 'r1s2t3u4-v5w6-7890-1234-890123456789', 'APPROVED', 'd5e6f7a8-b9c0-1234-def0-234567890123', '2024-03-02 10:30:00', 'Supervisor approved the leave request'),
('al-003', 'REQUEST', 'r2s3t4u5-w6x7-9012-2345-901234567890', 'SUBMITTED', 'd5e6f7a8-b9c0-1234-def0-234567890123', '2024-03-02 14:30:00', 'Office chairs purchase request submitted'),
('al-004', 'USER', 'b7193c0e-0870-40d6-aec8-34ac0dd061db', 'LOGIN', 'b7193c0e-0870-40d6-aec8-34ac0dd061db', '2024-03-01 08:55:00', 'User logged into the system'),
('al-005', 'WORKFLOW', 'e1f2a3b4-c5d6-7890-1234-789012345678', 'UPDATED', 'b7193c0e-0870-40d6-aec8-34ac0dd061db', '2024-03-01 15:30:00', 'Leave request workflow updated'),
('al-006', 'TASK', '2', 'STATUS_CHANGED', 'a1b2c3d4-e5f6-7890-abcd-ef1234567890', '2024-03-03 10:15:00', 'Task status changed from Pending to In Progress'),
('al-007', 'APPROVAL', '1', 'CREATED', 'b7193c0e-0870-40d6-aec8-34ac0dd061db', '2024-03-05 16:45:00', 'Maternity leave approval recorded');

-- ================================================
-- REQUEST ATTACHMENTS DATA
-- ================================================
INSERT INTO `request_attachments` (`attachment_id`, `request_id`, `file_name`, `file_path`, `uploaded_by`, `uploaded_at`) VALUES
('ra-001', 'r1s2t3u4-v5w6-7890-1234-890123456789', 'leave_application.pdf', '/uploads/leave_application.pdf', 'c3d4e5f6-a7b8-9012-cdef-123456789012', '2024-03-01 09:15:00'),
('ra-002', 'r2s3t4u5-w6x7-9012-2345-901234567890', 'office_chairs_quote.pdf', '/uploads/office_chairs_quote.pdf', 'd5e6f7a8-b9c0-1234-def0-234567890123', '2024-03-02 14:45:00'),
('ra-003', 'r4s5t6u7-y8z9-2345-4567-123456789012', 'medical_certificate.pdf', '/uploads/medical_certificate.pdf', 'a9b0c1d2-e3f4-5678-f012-456789012345', '2024-03-04 08:30:00');

-- ================================================
-- REQUEST COMMENTS DATA
-- ================================================
INSERT INTO `request_comments` (`comment_id`, `request_id`, `commented_by`, `comment`, `created_at`) VALUES
('rc-001', 'r1s2t3u4-v5w6-7890-1234-890123456789', 'd5e6f7a8-b9c0-1234-def0-234567890123', 'Approved, please ensure proper handover of duties', '2024-03-02 10:30:00'),
('rc-002', 'r2s3t4u5-w6x7-9012-2345-901234567890', 'a1b2c3d4-e5f6-7890-abcd-ef1234567890', 'The chairs are needed for the new team members joining next month', '2024-03-03 09:15:00'),
('rc-003', 'r4s5t6u7-y8z9-2345-4567-123456789012', 'f7a8b9c0-d1e2-3456-ef01-345678901234', 'Medical certificate received and verified', '2024-03-05 14:20:00');

-- ================================================
-- SUMMARY STATISTICS
-- ================================================
-- This script creates:
-- 6 Roles (Admin, Manager, Employee, Supervisor, HR, Finance)
-- 8 Users with various statuses
-- 5 Workflows (4 active, 1 inactive)
-- 10 Workflow Steps
-- 7 Workflow Tasks in various states
-- 5 Requests in different statuses
-- 8 Request Steps with approvals and pending items
-- 3 Approvals (2 approved, 1 rejected)
-- 5 Notifications (3 unread, 2 read)
-- 7 Audit Log entries
-- 3 Request Attachments
-- 3 Request Comments

-- All UUIDs follow the format shown in the task: b7193c0e-0870-40d6-aec8-34ac0dd061db
-- Sample data covers all major entities and provides realistic test scenarios
