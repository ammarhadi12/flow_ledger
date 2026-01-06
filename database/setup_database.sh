#!/bin/bash

# FlowLedger Database Setup Script
# This script sets up the FlowLedger database with schema and sample data

# Configuration
DB_NAME="flow_ledger"
DB_USER="root"
DB_PASSWORD=""
DB_HOST="localhost"
DB_PORT="3306"

# Colors for output
RED='\033[0;31m'
GREEN='\033[0;32m'
YELLOW='\033[1;33m'
NC='\033[0m' # No Color

# Function to print colored output
print_status() {
    echo -e "${GREEN}[INFO]${NC} $1"
}

print_warning() {
    echo -e "${YELLOW}[WARNING]${NC} $1"
}

print_error() {
    echo -e "${RED}[ERROR]${NC} $1"
}

# Function to check if MySQL is running
check_mysql() {
    if ! command -v mysql &> /dev/null; then
        print_error "MySQL client is not installed or not in PATH"
        exit 1
    fi
    
    print_status "MySQL client found"
}

# Function to test database connection
test_connection() {
    print_status "Testing database connection..."
    
    if mysql -h"$DB_HOST" -P"$DB_PORT" -u"$DB_USER" -p"$DB_PASSWORD" -e "USE $DB_NAME;" 2>/dev/null; then
        print_status "Database connection successful"
        return 0
    else
        print_warning "Could not connect to database. Please check your credentials."
        return 1
    fi
}

# Function to create database
create_database() {
    print_status "Creating database $DB_NAME..."
    
    mysql -h"$DB_HOST" -P"$DB_PORT" -u"$DB_USER" -p"$DB_PASSWORD" -e "CREATE DATABASE IF NOT EXISTS $DB_NAME CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;" 2>/dev/null
    
    if [ $? -eq 0 ]; then
        print_status "Database created successfully"
    else
        print_error "Failed to create database"
        exit 1
    fi
}

# Function to execute SQL files
execute_sql() {
    local sql_file=$1
    local description=$2
    
    if [ ! -f "$sql_file" ]; then
        print_error "SQL file not found: $sql_file"
        return 1
    fi
    
    print_status "Executing $description..."
    
    if mysql -h"$DB_HOST" -P"$DB_PORT" -u"$DB_USER" -p"$DB_PASSWORD" "$DB_NAME" < "$sql_file"; then
        print_status "$description completed successfully"
        return 0
    else
        print_error "Failed to execute $description"
        return 1
    fi
}

# Function to display usage
show_usage() {
    echo "FlowLedger Database Setup Script"
    echo ""
    echo "Usage: $0 [OPTIONS]"
    echo ""
    echo "Options:"
    echo "  -h, --help          Show this help message"
    echo "  -H, --host HOST     Database host (default: localhost)"
    echo "  -P, --port PORT     Database port (default: 3306)"
    echo "  -u, --user USER     Database user (default: root)"
    echo "  -p, --password PASS Database password"
    echo "  -d, --database DB   Database name (default: flow_ledger)"
    echo "  --schema-only       Only create schema, skip sample data"
    echo "  --data-only         Only insert sample data (requires existing schema)"
    echo ""
    echo "Examples:"
    echo "  $0                                    # Setup with default settings"
    echo "  $0 -u myuser -p mypass               # Use custom credentials"
    echo "  $0 --schema-only                     # Create schema only"
    echo "  $0 -H 192.168.1.100 -P 3307         # Use custom host and port"
}

# Parse command line arguments
SCHEMA_ONLY=false
DATA_ONLY=false

while [[ $# -gt 0 ]]; do
    case $1 in
        -h|--help)
            show_usage
            exit 0
            ;;
        -H|--host)
            DB_HOST="$2"
            shift 2
            ;;
        -P|--port)
            DB_PORT="$2"
            shift 2
            ;;
        -u|--user)
            DB_USER="$2"
            shift 2
            ;;
        -p|--password)
            DB_PASSWORD="$2"
            shift 2
            ;;
        -d|--database)
            DB_NAME="$2"
            shift 2
            ;;
        --schema-only)
            SCHEMA_ONLY=true
            shift
            ;;
        --data-only)
            DATA_ONLY=true
            shift
            ;;
        *)
            print_error "Unknown option: $1"
            show_usage
            exit 1
            ;;
    esac
done

# Main execution
print_status "Starting FlowLedger database setup..."
print_status "Host: $DB_HOST"
print_status "Port: $DB_PORT"
print_status "User: $DB_USER"
print_status "Database: $DB_NAME"

# Check if MySQL is available
check_mysql

# Execute based on flags
if [ "$DATA_ONLY" = true ]; then
    print_status "Inserting sample data only..."
    if test_connection; then
        execute_sql "sample_data_insert.sql" "Sample data insertion"
    else
        print_error "Cannot proceed without database connection"
        exit 1
    fi
elif [ "$SCHEMA_ONLY" = true ]; then
    print_status "Creating database schema only..."
    create_database
    execute_sql "flow_ledger.sql" "Schema creation"
else
    print_status "Full setup: creating schema and inserting sample data..."
    create_database
    execute_sql "flow_ledger.sql" "Schema creation"
    execute_sql "sample_data_insert.sql" "Sample data insertion"
fi

print_status "Setup completed successfully!"

# Display summary
print_status "Database Summary:"
echo "==============================================="
mysql -h"$DB_HOST" -P"$DB_PORT" -u"$DB_USER" -p"$DB_PASSWORD" "$DB_NAME" -e "
SELECT 
    'Users' as Entity, COUNT(*) as Count FROM users
UNION ALL
SELECT 
    'Roles' as Entity, COUNT(*) as Count FROM roles
UNION ALL
SELECT 
    'Workflows' as Entity, COUNT(*) as Count FROM workflows
UNION ALL
SELECT 
    'Requests' as Entity, COUNT(*) as Count FROM requests
UNION ALL
SELECT 
    'Tasks' as Entity, COUNT(*) as Count FROM workflow_tasks
UNION ALL
SELECT 
    'Notifications' as Entity, COUNT(*) as Count FROM notifications;
" 2>/dev/null

print_status "Setup complete! You can now start the FlowLedger application."
