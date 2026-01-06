@echo off
REM FlowLedger Database Setup Script for Windows (XAMPP Compatible)
REM This script sets up the FlowLedger database with schema and sample data
REM Updated to work with XAMPP installations

setlocal enabledelayedexpansion

REM Configuration
set DB_NAME=flow_ledger
set DB_USER=root
set DB_PASSWORD=
set DB_HOST=localhost
set DB_PORT=3306

REM XAMPP Detection
set XAMPP_MYSQL=C:\xampp\mysql\bin\mysql.exe
set XAMPP_MYSQL_ALT=C:\xampp\mysql\bin

REM Default values for parameters
set SCHEMA_ONLY=false
set DATA_ONLY=false
set SHOW_HELP=false
set USE_XAMPP=false

REM Parse command line arguments
:parse_args
if "%~1"=="" goto main
if "%~1"=="-h" goto show_help
if "%~1"=="--help" goto show_help
if "%~1"=="-H" set DB_HOST=%~2& shift& shift& goto parse_args
if "%~1"=="--host" set DB_HOST=%~2& shift& shift& goto parse_args
if "%~1"=="-P" set DB_PORT=%~2& shift& shift& goto parse_args
if "%~1"=="--port" set DB_PORT=%~2& shift& shift& goto parse_args
if "%~1"=="-u" set DB_USER=%~2& shift& shift& goto parse_args
if "%~1"=="--user" set DB_USER=%~2& shift& shift& goto parse_args
if "%~1"=="-p" set DB_PASSWORD=%~2& shift& shift& goto parse_args
if "%~1"=="--password" set DB_PASSWORD=%~2& shift& shift& goto parse_args
if "%~1"=="-d" set DB_NAME=%~2& shift& shift& goto parse_args
if "%~1"=="--database" set DB_NAME=%~2& shift& shift& goto parse_args
if "%~1"=="--schema-only" set SCHEMA_ONLY=true& shift& goto parse_args
if "%~1"=="--data-only" set DATA_ONLY=true& shift& goto parse_args
if "%~1"=="--xampp" set USE_XAMPP=true& shift& goto parse_args
echo Unknown option: %~1
goto show_help

:show_help
echo FlowLedger Database Setup Script for Windows (XAMPP Compatible)
echo.
echo Usage: %~nx0 [OPTIONS]
echo.
echo Options:
echo   -h, --help          Show this help message
echo   -H, --host HOST     Database host (default: localhost)
echo   -P, --port PORT     Database port (default: 3306)
echo   -u, --user USER     Database user (default: root)
echo   -p, --password PASS Database password
echo   -d, --database DB   Database name (default: flow_ledger)
echo   --schema-only       Only create schema, skip sample data
echo   --data-only         Only insert sample data (requires existing schema)
echo   --xampp             Force use of XAMPP MySQL (if auto-detection fails)
echo.
echo Examples:
echo   %~nx0                                    # Auto-detect MySQL (XAMPP or system)
echo   %~nx0 --xampp                           # Force XAMPP usage
echo   %~nx0 -u myuser -p mypass               # Use custom credentials
echo   %~nx0 --schema-only                     # Create schema only
echo.
echo Note: If password contains special characters, enclose it in quotes
echo This script will automatically detect XAMPP installations.
echo.
goto end

:main
echo ================================================
echo FlowLedger Database Setup Script for Windows
echo ================================================
echo.
echo Configuration:
echo   Host:     %DB_HOST%
echo   Port:     %DB_PORT%
echo   User:     %DB_USER%
echo   Database: %DB_NAME%
echo.

REM Try to find MySQL client
set MYSQL_CMD=mysql

REM Check if mysql command is available
mysql --version >nul 2>&1
if errorlevel 1 (
    echo [INFO] System MySQL not found, checking for XAMPP...
    
    REM Check for XAMPP MySQL
    if exist "%XAMPP_MYSQL%" (
        echo [INFO] Found XAMPP MySQL at %XAMPP_MYSQL%
        set MYSQL_CMD="%XAMPP_MYSQL%"
        set USE_XAMPP=true
    ) else (
        REM Try alternative XAMPP paths
        set XAMPP_PATHS=C:\xampp\mysql\bin\mysql.exe;D:\xampp\mysql\bin\mysql.exe;E:\xampp\mysql\bin\mysql.exe;F:\xampp\mysql\bin\mysql.exe
        
        for %%p in (%XAMPP_PATHS%) do (
            if exist "%%p" (
                echo [INFO] Found XAMPP MySQL at %%p
                set MYSQL_CMD="%%p"
                set USE_XAMPP=true
                goto found_xampp
            )
        )
        
        found_xampp:
        if "%USE_XAMPP%"=="false" (
            echo [ERROR] MySQL client not found in system PATH or XAMPP installation
            echo.
            echo Solutions:
            echo 1. Add MySQL to system PATH:
            echo    - Find your MySQL installation (usually C:\Program Files\MySQL\MySQL Server X.X\bin)
            echo    - Add it to system PATH in Environment Variables
            echo.
            echo 2. Use XAMPP (detected XAMPP is running on port 3306):
            echo    - Option A: Add XAMPP MySQL to PATH
            echo      Add C:\xampp\mysql\bin to your system PATH
            echo    - Option B: Use full path to XAMPP MySQL
            echo      %XAMPP_MYSQL% -h%DB_HOST% -P%DB_PORT% -u%DB_USER% flow_ledger ^< sample_data_insert.sql
            echo.
            echo 3. Use phpMyAdmin (XAMPP Control Panel):
            echo    - Open http://localhost/phpmyadmin
            echo    - Import the SQL files manually
            goto end
        )
    )
) else (
    echo [INFO] Using system MySQL client
)

REM Build connection string
set CONN_STR=-h%DB_HOST% -P%DB_PORT% -u%DB_USER%
if not "%DB_PASSWORD%"=="" set CONN_STR=%CONN_STR% -p%DB_PASSWORD%

REM Test database connection
echo [INFO] Testing database connection...
%MYSQL_CMD% %CONN_STR% -e "USE %DB_NAME%;" >nul 2>&1
if errorlevel 1 (
    echo [WARNING] Could not connect to database. Database may not exist.
    echo [INFO] Attempting to create database...
    
    %MYSQL_CMD% %CONN_STR% -e "CREATE DATABASE IF NOT EXISTS %DB_NAME% CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;" >nul 2>&1
    if errorlevel 1 (
        echo [ERROR] Failed to create database
        echo Please check your MySQL credentials and permissions
        goto end
    )
    echo [INFO] Database created successfully
) else (
    echo [INFO] Database connection successful
)

REM Execute based on flags
if "%DATA_ONLY%"=="true" (
    echo [INFO] Inserting sample data only...
    %MYSQL_CMD% %CONN_STR% %DB_NAME% < sample_data_insert.sql
    if errorlevel 1 (
        echo [ERROR] Failed to insert sample data
        goto end
    )
    echo [INFO] Sample data insertion completed successfully
) else if "%SCHEMA_ONLY%"=="true" (
    echo [INFO] Creating database schema only...
    %MYSQL_CMD% %CONN_STR% %DB_NAME% < flow_ledger.sql
    if errorlevel 1 (
        echo [ERROR] Failed to create schema
        goto end
    )
    echo [INFO] Schema creation completed successfully
) else (
    echo [INFO] Full setup: creating schema and inserting sample data...
    %MYSQL_CMD% %CONN_STR% %DB_NAME% < flow_ledger.sql
    if errorlevel 1 (
        echo [ERROR] Failed to create schema
        goto end
    )
    echo [INFO] Schema creation completed successfully
    
    %MYSQL_CMD% %CONN_STR% %DB_NAME% < sample_data_insert.sql
    if errorlevel 1 (
        echo [ERROR] Failed to insert sample data
        goto end
    )
    echo [INFO] Sample data insertion completed successfully
)

echo.
echo [INFO] Setup completed successfully!
echo.

REM Display summary
echo Database Summary:
echo ================================================
%MYSQL_CMD% %CONN_STR% %DB_NAME% -e "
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
" 2>nul

echo.
echo [INFO] Setup complete! You can now start the FlowLedger application.
echo.
echo Next steps:
echo 1. Start the backend: cd ..\backend && mvn spring-boot:run
echo 2. Start the frontend: cd ..\frontend && npm start
echo 3. Open browser: http://localhost:3000
echo.

:end
pause
