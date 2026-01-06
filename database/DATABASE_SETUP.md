# FlowLedger Database Setup Guide

This guide provides instructions for setting up the FlowLedger database with schema and sample data.

## 📁 Database Files Overview

```
database/
├── flow_ledger.sql          # Database schema definition
├── sample_data_insert.sql   # Sample data for testing
├── setup_database.sh        # Linux/macOS setup script
├── setup_database.bat       # Windows setup script
├── DATABASE_SETUP.md        # This documentation
└── SAMPLE_DATA_README.md    # Sample data documentation
```

## 🚀 Quick Start

### Prerequisites

- MySQL 8.0+ or MariaDB 10.4+
- MySQL client tools installed and accessible via command line
- Appropriate database permissions (CREATE, INSERT, SELECT, etc.)

### Option 1: Automated Setup (Recommended)

#### Windows
```cmd
cd database
setup_database.bat
```

#### Linux/macOS
```bash
cd database
chmod +x setup_database.sh
./setup_database.sh
```

### Option 2: Manual Setup

```sql
-- 1. Create database
CREATE DATABASE flow_ledger CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;

-- 2. Import schema
mysql -u root -p flow_ledger < flow_ledger.sql

-- 3. Import sample data
mysql -u root -p flow_ledger < sample_data_insert.sql
```

## 📋 Script Options

### Basic Usage

```bash
# Default setup (schema + sample data)
./setup_database.sh                    # Linux/macOS
setup_database.bat                     # Windows

# With custom credentials
./setup_database.sh -u myuser -p mypassword
setup_database.bat -u myuser -p mypassword
```

### Advanced Options

| Option | Description | Example |
|--------|-------------|---------|
| `--help` | Show help message | `./setup_database.sh --help` |
| `--host` | Database host | `--host 192.168.1.100` |
| `--port` | Database port | `--port 3307` |
| `--user` | Database user | `--user flowledger_user` |
| `--password` | Database password | `--password 'secure_pass123'` |
| `--database` | Database name | `--database flow_ledger_dev` |
| `--schema-only` | Create schema only | `--schema-only` |
| `--data-only` | Insert data only | `--data-only` |

### Examples

```bash
# Production setup with specific credentials
./setup_database.sh -h prod-db.company.com -u flowledger_admin -p 'SecurePass123!' -d flow_ledger_prod

# Development setup (schema only)
./setup_database.sh --schema-only -u dev_user -p dev_pass

# Remote database setup
./setup_database.sh -h 192.168.1.50 -P 3307 -u remote_user -p remote_pass

# Re-insert sample data (requires existing schema)
./setup_database.sh --data-only -u root -p
```

## 🔧 Configuration

### Database Configuration

The scripts use these default values:
- **Host**: `localhost`
- **Port**: `3306`
- **User**: `root`
- **Database**: `flow_ledger`

### Custom Configuration

Create a configuration file (optional):

**Linux/macOS** (`database/.env`):
```bash
DB_HOST=localhost
DB_PORT=3306
DB_USER=flowledger_user
DB_PASSWORD=your_password
DB_NAME=flow_ledger
```

**Windows** (`database\.env`):
```cmd
DB_HOST=localhost
DB_PORT=3306
DB_USER=flowledger_user
DB_PASSWORD=your_password
DB_NAME=flow_ledger
```

## 🔍 Troubleshooting

### Common Issues

#### 1. MySQL Client Not Found
```
[ERROR] MySQL client is not installed or not in PATH
```

**Solution**: Install MySQL client or add MySQL to PATH

#### 2. Access Denied
```
[ERROR] Failed to create database
```

**Solution**: 
- Verify MySQL credentials
- Check user permissions
- Ensure MySQL service is running

#### 3. Database Exists
```
[WARNING] Could not connect to database
```

**Solution**: The script will attempt to create the database. If it fails, manually drop and recreate:

```sql
DROP DATABASE IF EXISTS flow_ledger;
CREATE DATABASE flow_ledger CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;
```

#### 4. Character Set Issues
```
ERROR 1273 (HY000): Unknown collation: 'utf8mb4_unicode_ci'
```

**Solution**: Use a different collation:

```sql
CREATE DATABASE flow_ledger CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci;
```

### Verbose Mode

For debugging, add verbose flags:

```bash
# Linux/macOS
./setup_database.sh -v

# Windows
mysql -v -u root -p flow_ledger < sample_data_insert.sql
```

### Manual Verification

After setup, verify the database:

```sql
USE flow_ledger;

-- Check tables
SHOW TABLES;

-- Check record counts
SELECT 'Users' as Entity, COUNT(*) as Count FROM users
UNION ALL
SELECT 'Roles' as Entity, COUNT(*) as Count FROM roles
UNION ALL
SELECT 'Workflows' as Entity, COUNT(*) as Count FROM workflows;

-- Check specific data
SELECT * FROM users WHERE full_name = 'John Admin';
```

## 📊 Database Summary

After successful setup, you should have:

| Entity | Count | Description |
|--------|-------|-------------|
| Roles | 6 | Admin, Manager, Employee, Supervisor, HR, Finance |
| Users | 8 | Various users with different roles |
| Workflows | 5 | Different workflow templates |
| Requests | 5 | Sample requests in various states |
| Tasks | 7 | Workflow tasks with different statuses |
| Notifications | 5 | System notifications |
| Audit Logs | 7 | Activity tracking records |

## 🔒 Security Considerations

### Password Security

- **Never commit passwords** to version control
- Use environment variables for production
- Consider using MySQL configuration files with restricted permissions

### User Permissions

For production, create a dedicated database user:

```sql
CREATE USER 'flowledger_app'@'localhost' IDENTIFIED BY 'secure_password';
GRANT SELECT, INSERT, UPDATE, DELETE ON flow_ledger.* TO 'flowledger_app'@'localhost';
FLUSH PRIVILEGES;
```

### Network Security

- Use SSL connections for remote databases
- Restrict database access to application servers only
- Consider VPN or SSH tunneling for remote access

## 🔄 Resetting the Database

To completely reset the database:

```bash
# Drop and recreate
mysql -u root -p -e "DROP DATABASE IF EXISTS flow_ledger; CREATE DATABASE flow_ledger CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;"

# Run setup again
./setup_database.sh -u root -p
```

## 📞 Support

If you encounter issues:

1. Check the troubleshooting section above
2. Verify your MySQL/MariaDB version compatibility
3. Ensure all prerequisites are installed
4. Check file permissions for scripts
5. Review the sample data documentation

## 🔗 Next Steps

After database setup:

1. **Start Backend**: `cd ../backend && mvn spring-boot:run`
2. **Start Frontend**: `cd ../frontend && npm start`
3. **Test Login**: Use credentials from sample data
4. **Explore Features**: Navigate through the application

For detailed information about the sample data, see [SAMPLE_DATA_README.md](./SAMPLE_DATA_README.md).
