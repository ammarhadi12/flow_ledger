# Enterprise Workflow & Approval Orchestration Platform

A sophisticated full-stack enterprise workflow management system built with Spring Boot (Backend) and React (Frontend), specifically designed to work with your existing `flow_ledger` database schema.

## 🎯 **Key Features**

### **Advanced Workflow System**
- **Workflow Templates**: Define reusable workflow processes with ordered steps
- **Role-Based Approvals**: Assign approval steps to specific user roles
- **Request Management**: Track individual workflow instances (requests)
- **Step-Level Decisions**: Granular approval control with PENDING/APPROVED/REJECTED states

### **Enhanced User Management**
- **UUID-Based Identity**: All entities use UUID primary keys for security
- **Flexible Role System**: Many-to-many user-role relationships
- **User Status Tracking**: ACTIVE/INACTIVE/LOCKED user states
- **Audit Trail**: Complete activity logging with entity tracking

### **Communication & Collaboration**
- **Notifications**: Real-time user notifications
- **Comments System**: Collaborative commenting on requests
- **File Attachments**: Document and media file support
- **Status Tracking**: Real-time workflow progress monitoring

## 🏗️ **Architecture Overview**

### **Backend (Spring Boot)**
- **Framework**: Spring Boot 3.x with Java 17
- **Database**: MySQL with your existing `flow_ledger` schema
- **Security**: Spring Security with JWT authentication
- **Architecture**: Clean layered design with UUID support
- **API Design**: RESTful endpoints with comprehensive DTOs

### **Frontend (React)**
- **Framework**: React 18 with functional components and hooks
- **UI Library**: Material-UI 5 for professional enterprise design
- **State Management**: React Context for authentication
- **Routing**: React Router 6 for seamless navigation
- **Forms**: React Hook Form with validation
- **Responsive**: Mobile-first design approach

## 📊 **Database Schema (Your Existing Schema)**

The application is specifically designed for your `flow_ledger` database:

### **Core Entities:**
- **users** - User accounts with UUID IDs and status tracking
- **roles** - Role definitions for RBAC
- **user_roles** - Many-to-many user-role relationships
- **workflows** - Workflow templates with active/inactive states
- **workflow_steps** - Ordered workflow steps with role-based approvals
- **requests** - Active workflow instances
- **request_steps** - Step-by-step request progress tracking
- **audit_logs** - Comprehensive activity logging
- **notifications** - User notification system
- **request_attachments** - File attachment support
- **request_comments** - Collaborative commenting

## 🛠️ **Setup Instructions**

### **Prerequisites**
- Java 17 or higher
- Node.js 16 or higher
- MySQL with your existing `flow_ledger` database
- Maven 3.6 or higher

### **Database Configuration**
Your existing database is already configured:
```properties
spring.datasource.url=jdbc:mysql://localhost:3306/flow_ledger
spring.datasource.username=root
spring.datasource.password=low_ledger
```

### **Backend Setup**
```bash
cd backend
mvn clean install
mvn spring-boot:run
# Backend starts on http://localhost:8080
```

### **Frontend Setup**
```bash
cd frontend
npm install
npm start
# Frontend starts on http://localhost:3000
```

## 👥 **User Management**

### **Role-Based Access Control**
- **Admin**: Full system access, user management, audit logs
- **Manager**: Workflow creation, request management, approvals
- **Employee**: Request creation, task execution, collaboration

### **Demo Accounts**
The application will work with your existing user data. Sample roles include:
- **Administrator** - System administration
- **Manager** - Workflow and team management
- **Employee** - Request creation and execution

## 🔑 **API Endpoints**

### **Authentication**
- `POST /api/auth/login` - User authentication
- `GET /api/auth/me` - Current user information

### **Workflow Management**
- `GET /api/workflows` - Get all workflows
- `POST /api/workflows` - Create new workflow
- `PUT /api/workflows/{id}` - Update workflow
- `GET /api/workflows/{id}/steps` - Get workflow steps

### **Request Management**
- `GET /api/requests` - Get all requests
- `POST /api/requests` - Create new request
- `PUT /api/requests/{id}` - Update request
- `GET /api/requests/{id}/steps` - Get request steps

### **Step Management**
- `PUT /api/request-steps/{id}/approve` - Approve step
- `PUT /api/request-steps/{id}/reject` - Reject step
- `GET /api/request-steps/pending` - Get pending steps

### **User Management**
- `GET /api/users` - Get all users (Admin only)
- `POST /api/users` - Create user
- `PUT /api/users/{id}` - Update user

### **Notifications & Comments**
- `GET /api/notifications` - Get user notifications
- `POST /api/requests/{id}/comments` - Add comment
- `GET /api/requests/{id}/attachments` - Get attachments

### **Audit & Reports**
- `GET /api/audit-logs` - Get audit logs (Admin only)

## 🎨 **Frontend Features**

### **Modern Interface**
- **Dashboard**: Overview of user requests, pending approvals, notifications
- **Workflow Builder**: Visual workflow creation with step management
- **Request Tracking**: Real-time request progress monitoring
- **Collaboration**: Comments, attachments, and notifications
- **Admin Panel**: User management, audit logs, system configuration

### **User Experience**
- **Responsive Design**: Works on desktop, tablet, and mobile
- **Real-time Updates**: Live notification system
- **Drag & Drop**: Intuitive workflow building
- **Advanced Filtering**: Search and filter requests, workflows, users
- **Export Capabilities**: Generate reports and export data

## 🔒 **Security Features**

- **JWT Authentication**: Stateless token-based authentication
- **UUID Security**: All entities use UUID primary keys
- **Role-Based Access**: Granular permission system
- **Input Validation**: Comprehensive validation on both frontend and backend
- **Audit Logging**: Complete activity tracking for compliance
- **Secure File Upload**: Safe file attachment handling

## 📈 **Workflow Process**

### **1. Workflow Definition**
1. Create workflow template with ordered steps
2. Assign approver roles to each step
3. Configure mandatory vs optional steps

### **2. Request Execution**
1. User creates request using workflow template
2. System creates request steps based on workflow
3. Steps are assigned to users based on roles
4. Approvers review and make decisions

### **3. Progress Tracking**
1. Real-time status updates
2. Notification system for stakeholders
3. Comment system for collaboration
4. File attachments for supporting documents

## 🚀 **Deployment Ready**

The application is production-ready with:
- **Environment Configuration**: Separate dev/prod settings
- **Database Migrations**: Automatic schema updates
- **Error Handling**: Comprehensive error management
- **Logging**: Detailed application and audit logging
- **Performance**: Optimized queries and caching
- **Monitoring**: Health checks and metrics

## 📋 **Next Steps**

1. **Configure Database**: Ensure your `flow_ledger` database is accessible
2. **Start Backend**: Run the Spring Boot application
3. **Start Frontend**: Launch the React development server
4. **Create Workflows**: Define your organizational workflows
5. **Train Users**: Onboard team members to the new system

## 🆘 **Support**

- **Documentation**: Comprehensive API and user documentation
- **Sample Data**: Demo workflows and requests for testing
- **Error Handling**: Clear error messages and troubleshooting
- **Logging**: Detailed logs for debugging and monitoring

---

**Enterprise Workflow & Approval Orchestration Platform** - Seamlessly integrated with your existing `flow_ledger` database for maximum efficiency and minimal migration overhead.

