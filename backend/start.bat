@echo off
echo Starting What2Eat Backend Service...
echo.

echo Checking MySQL connection...
mysql -u root -p -e "SHOW DATABASES;" 2>nul
if %errorlevel% neq 0 (
    echo Error: Cannot connect to MySQL. Please ensure MySQL is running and credentials are correct.
    pause
    exit /b 1
)

echo MySQL connection successful!
echo.

echo Checking if what2eat database exists...
mysql -u root -p -e "USE what2eat; SHOW TABLES;" 2>nul
if %errorlevel% neq 0 (
    echo Creating what2eat database...
    mysql -u root -p < init-database.sql
    if %errorlevel% neq 0 (
        echo Error: Failed to create database.
        pause
        exit /b 1
    )
    echo Database created successfully!
) else (
    echo Database what2eat already exists.
)

echo.
echo Starting Spring Boot application...
mvn spring-boot:run -Dspring-boot.run.profiles=dev

pause