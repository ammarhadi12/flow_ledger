# Enterprise Workflow & Approval Orchestration Platform

A full-stack enterprise workflow management system built with Spring Boot (Backend) and React (Frontend). This platform enables organizations to create, manage, and track workflow processes with role-based access control and comprehensive audit logging.

## 🚀 Features

### Core Functionality
- **User Authentication & Authorization**: JWT-based authentication with role-based access control (Admin, Manager, Employee)
- **Workflow Management**: Create, edit, and manage workflows with multiple tasks
- **Task Assignment & Tracking**: Assign tasks to users and track their progress through various stages
- **Approval System**: Comprehensive approval workflow with comments and status tracking
- **Audit Logging**: Complete audit trail of all system activities
- **Responsive UI**: Modern, responsive interface built with Material-UI

### User Roles
- **Admin**: Full system access, user management, audit logs
- **Manager**: Workflow creation, task assignment, approvals
- **Employee**: Task execution, approval requests

## 🏗️ Architecture

### Backend (Spring Boot)
- **Framework**: Spring Boot 3.x with Java 17
- **Security**: Spring Security with JWT authentication
- **Database**: MySQL with Spring Data JPA
- **Architecture**: Clean layered architecture (Controller → Service → Repository)
- **Features**: 
  - RESTful API design
  - Comprehensive error handling
  - Input validation
  - Audit logging
  - Role-based security

### Frontend (React)
- **Framework**: React 18 with functional components and hooks
- **UI Library**: Material-UI 5 for professional design
- **State Management**: React Context for authentication
- **Routing**: React Router 6 for navigation
- **Forms**: React Hook Form for form management
- **API Client**: Axios with JWT interceptors

## 📁 Project Structure

```
flow_ledger/
├── backend/                    # Spring Boot Application
│   ├── src/main/java/com/flowledger/
│   │   ├── config/            # Security, database configuration
│   │   ├── controller/        # REST controllers
│   │   ├── service/           # Business logic layer
│   │   ├── repository/        # Data access layer
│   │   ├── model/             # Entity models
│   │   ├── dto/               # Data Transfer Objects
│   │   ├── security/          # Security configurations
│   │   └── exception/         # Custom exceptions
│   ├── src/test/              # Test classes
│   └── pom.xml
├── frontend/                   # React Application
│   ├── public/
│   ├── src/
│   │   ├── components/        # Reusable UI components
│   │   ├── pages/            # Main application pages
│   │   ├── services/         # API communication
│   │   ├── context/          # React Context for auth/state
│   │   ├── hooks/            # Custom React hooks
│   │   └── utils/            # Utility functions
│   └── package.json
├── database/                   # Database Scripts
│   ├── schema.sql            # Database schema
│   └── sample_data.sql       # Sample data for demonstration
└── README.md
```

## 🛠️ Setup Instructions

### Prerequisites
- Java 17 or higher
- Node.js 16 or higher
- MySQL 8.0 or higher
- Maven 3.6 or higher

### Database Setup

1. **Create MySQL Database**:
   ```sql
   CREATE DATABASE flow_ledger_schema;
   ```

2. **Run Database Scripts**:
   ```bash
   mysql -u root -p flow_ledger_schema < database/schema.sql
   mysql -u root -p flow_ledger_schema < database/sample_data.sql
   ```

### Backend Setup

1. **Navigate to backend directory**:
   ```bash
   cd backend
   ```

2. **Update database configuration** in `src/main/resources/application.properties`:
   ```properties
   spring.datasource.url=jdbc:mysql://localhost:3306/flow_ledger_schema
   spring.datasource.username=your_username
   spring.datasource.password=your_password
   ```

3. **Build and run the backend**:
   ```bash
   mvn clean install
   mvn spring-boot:run
   ```

The backend will start on `http://localhost:8080`

### Frontend Setup

1. **Navigate to frontend directory**:
   ```bash
   cd frontend
   ```

2. **Install dependencies**:
   ```bash
   npm install
   ```

3. **Start the development server**:
   ```bash
   npm start
   ```

The frontend will start on `http://localhost:3000`

## 👥 Demo Accounts

The system comes with pre-configured demo accounts:

| Role | Username | Password | Permissions |
|------|----------|----------|-------------|
| Admin | admin_user | password123 | Full system access, user management, audit logs |
| Manager | manager_user | password123 | Workflow creation, task assignment, approvals |
| Employee | employee_user | password123 | Task execution, approval requests |

## 🔑 API Endpoints

### Authentication
- `POST /api/auth/login` - User login
- `GET /api/auth/me` - Get current user info

### Workflows
- `GET /api/workflows` - Get all workflows
- `POST /api/workflows` - Create new workflow
- `PUT /api/workflows/{id}` - Update workflow
- `DELETE /api/workflows/{id}` - Delete workflow

### Tasks
- `GET /api/tasks` - Get all tasks
- `POST /api/tasks` - Create new task
- `PUT /api/tasks/{id}` - Update task
- `PUT /api/tasks/{id}/status` - Update task status
- `PUT /api/tasks/{id}/assign` - Assign task to user

### Approvals
- `GET /api/approvals` - Get all approvals
- `POST /api/approvals/approve` - Approve task
- `POST /api/approvals/reject` - Reject task

### Users (Admin only)
- `GET /api/users` - Get all users
- `POST /api/users` - Create new user
- `PUT /api/users/{id}` - Update user
- `DELETE /api/users/{id}` - Delete user

### Audit Logs (Admin only)
- `GET /api/audit-logs` - Get audit logs

## 🎨 Frontend Features

### Pages
- **Login**: Secure authentication with form validation
- **Dashboard**: Overview of user activities and statistics
- **Workflows**: Create and manage workflows
- **Tasks**: View and manage assigned tasks
- **Approvals**: Review and approve/reject tasks
- **Users**: User management (Admin only)
- **Audit Logs**: System activity tracking (Admin only)

### Components
- **Layout**: Responsive navigation with role-based menu items
- **LoadingSpinner**: Loading states for better UX
- **Form Components**: Reusable form elements with validation

## 🔒 Security Features

- **JWT Authentication**: Stateless token-based authentication
- **Password Hashing**: BCrypt encryption for secure password storage
- **Role-Based Access Control**: Fine-grained permissions based on user roles
- **Input Validation**: Comprehensive validation on both frontend and backend
- **SQL Injection Prevention**: JPA protects against SQL injection attacks
- **XSS Protection**: Input sanitization and output encoding

## 🧪 Testing

### Backend Testing
```bash
cd backend
mvn test
```

### Frontend Testing
```bash
cd frontend
npm test
```

## 📊 Sample Data

The system includes comprehensive sample data:
- 3 user roles (Admin, Manager, Employee)
- Sample workflows with multiple tasks
- Task assignments and status updates
- Approval records with comments
- Audit log entries

## 🚀 Deployment

### Backend Deployment
1. Build the JAR file: `mvn clean package`
2. Deploy the JAR file to your server
3. Configure database connection in application.properties
4. Run: `java -jar flow-ledger-backend.jar`

### Frontend Deployment
1. Build the production version: `npm run build`
2. Deploy the `build` folder to your web server
3. Configure API endpoint in the production environment

## 🔧 Configuration

### Backend Configuration
Key configuration options in `application.properties`:
- Database connection settings
- JWT secret and expiration
- CORS settings
- Logging levels

### Frontend Configuration
Key configuration in `src/services/apiClient.js`:
- API base URL
- Request/response interceptors
- Error handling

## 🤝 Contributing

1. Fork the repository
2. Create a feature branch
3. Make your changes
4. Add tests for new functionality
5. Submit a pull request

## 📄 License

This project is licensed under the MIT License - see the LICENSE file for details.

## 🆘 Support

For support and questions:
- Create an issue in the GitHub repository
- Check the documentation
- Review the sample code and API endpoints

## 🔮 Future Enhancements

- Real-time notifications
- Workflow templates
- Advanced reporting and analytics
- File attachment support
- Mobile application
- Integration with external systems
- Advanced workflow conditions and branching
- Email notifications
- Calendar integration

