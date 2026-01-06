# FlowLedger Database Setup - XAMPP Guide

## 🔧 XAMPP Configuration

Since you're using XAMPP, here are multiple ways to set up the FlowLedger database:

## Method 1: Using XAMPP MySQL Client (Recommended)

### Step 1: Use the XAMPP-compatible script
```cmd
cd database
setup_database_xampp.bat --xampp
```

### Step 2: Manual XAMPP MySQL commands
If the script doesn't work, use XAMPP's MySQL directly:

```cmd
cd database
C:\xampp\mysql\bin\mysql.exe -h localhost -P 3306 -u root flow_ledger < flow_ledger.sql
C:\xampp\mysql\bin\mysql.exe -h localhost -P 3306 -u root flow_ledger < sample_data_insert.sql
```

## Method 2: Using phpMyAdmin (Easiest)

### Step 1: Open phpMyAdmin
1. Start XAMPP Control Panel
2. Make sure Apache and MySQL are running
3. Open browser and go to: http://localhost/phpmyadmin

### Step 2: Create Database
1. Click "New" to create a new database
2. Database name: `flow_ledger`
3. Collation: `utf8mb4_unicode_ci`
4. Click "Create"

### Step 3: Import Schema
1. Click on the `flow_ledger` database
2. Go to "Import" tab
3. Choose file: `flow_ledger.sql`
4. Click "Go"

### Step 4: Import Sample Data
1. Still in the `flow_ledger` database
2. Go to "Import" tab again
3. Choose file: `sample_data_insert.sql`
4. Click "Go"

## Method 3: Add XAMPP to System PATH

### Step 1: Find XAMPP MySQL Path
Usually: `C:\xampp\mysql\bin`

### Step 2: Add to PATH
1. Right-click "This PC" → Properties
2. Click "Advanced system settings"
3. Click "Environment Variables"
4. In "System Variables", find "Path"
5. Click "Edit"
6. Add: `C:\xampp\mysql\bin`
7. Click "OK" on all windows

### Step 3: Test
Open new Command Prompt and run:
```cmd
mysql --version
```

### Step 4: Run Setup
```cmd
cd database
setup_database.bat
```

## Method 4: Manual MySQL Commands

### If MySQL is accessible via command line:
```cmd
# Create database
mysql -u root -e "CREATE DATABASE flow_ledger CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;"

# Import schema
mysql -u root flow_ledger < flow_ledger.sql

# Import sample data
mysql -u root flow_ledger < sample_data_insert.sql
```

## 🔍 Troubleshooting XAMPP Issues

### MySQL Port Issues
If XAMPP MySQL is on a different port:
```cmd
# Check XAMPP MySQL port in phpMyAdmin or XAMPP config
# Usually 3306, but might be 3307 or other
mysql -h localhost -P 3307 -u root flow_ledger < sample_data_insert.sql
```

### XAMPP MySQL Paths (common locations)
```
C:\xampp\mysql\bin\mysql.exe
D:\xampp\mysql\bin\mysql.exe
E:\xampp\mysql\bin\mysql.exe
F:\xampp\mysql\bin\mysql.exe
```

### Permission Issues
If you get access denied errors:
1. Check MySQL user permissions in phpMyAdmin
2. Default XAMPP MySQL usually has root user with no password
3. Try: `mysql -u root` (no password)

## 📊 Verification Steps

After setup, verify the data in phpMyAdmin:

### Check Tables
```sql
USE flow_ledger;
SHOW TABLES;
```

### Check Sample Data
```sql
-- Count records
SELECT 
    'Users' as Entity, COUNT(*) as Count FROM users
UNION ALL
SELECT 
    'Roles' as Entity, COUNT(*) as Count FROM roles
UNION ALL
SELECT 
    'Workflows' as Entity, COUNT(*) as Count FROM workflows;
```

### Check Specific User (your UUID)
```sql
SELECT * FROM users WHERE user_id = 'b7193c0e-0870-40d6-aec8-34ac0dd061db';
```

## 🚀 Quick Start Commands

### Windows Command Prompt (if PATH is set)
```cmd
cd database
setup_database.bat
```

### Windows Command Prompt (XAMPP direct)
```cmd
cd database
C:\xampp\mysql\bin\mysql.exe -h localhost -P 3306 -u root flow_ledger < flow_ledger.sql
C:\xampp\mysql\bin\mysql.exe -h localhost -P 3306 -u root flow_ledger < sample_data_insert.sql
```

### Using phpMyAdmin
1. http://localhost/phpmyadmin
2. Create database: `flow_ledger`
3. Import: `flow_ledger.sql`
4. Import: `sample_data_insert.sql`

## 📋 Expected Results

After successful setup, you should see these tables:
- approvals
- audit_logs
- notifications
- requests
- request_attachments
- request_comments
- request_steps
- roles
- users
- user_roles
- workflows
- workflow_steps
- workflow_tasks

And sample data including the user with UUID: `b7193c0e-0870-40d6-aec8-34ac0dd061db`

## 🔧 XAMPP Configuration Tips

### Check XAMPP MySQL Status
1. Open XAMPP Control Panel
2. Look for "MySQL" row
3. Should show "Running" in green

### XAMPP MySQL Configuration File
If you need to check MySQL settings:
- File: `C:\xampp\mysql\bin\my.ini`
- Common issues: port conflicts, authentication settings

### Reset XAMPP MySQL Password (if needed)
```sql
-- In phpMyAdmin SQL tab
ALTER USER 'root'@'localhost' IDENTIFIED BY 'new_password';
FLUSH PRIVILEGES;
```

## 🎯 Next Steps

After database setup:
1. Start FlowLedger backend: `cd ../backend && mvn spring-boot:run`
2. Start FlowLedger frontend: `cd ../frontend && npm start`
3. Access application: http://localhost:3000
4. Test login with sample users from the documentation

Choose the method that works best for your XAMPP setup!
