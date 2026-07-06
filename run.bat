@echo off
chcp 65001 >nul
setlocal enabledelayedexpansion

echo.
echo  ======================================
echo   Campus Lost and Found System - Deploy
echo  ======================================
echo.

REM 1. Check Java
echo [1/4] Checking Java...
where java >nul 2>&1
if %errorlevel% neq 0 (
    echo [ERROR] Java not found! Please install JDK 1.8+
    echo          Download: https://adoptium.net
    pause
    exit /b 1
)
java -version 2>&1 | findstr /i "version"
echo        Java OK

REM 2. Check Maven
echo [2/4] Checking Maven...
where mvn >nul 2>&1
if %errorlevel% neq 0 (
    echo [ERROR] Maven not found! Please install Maven 3.6+
    echo          Download: https://maven.apache.org/download.cgi
    pause
    exit /b 1
)
call mvn -version 2>&1 | findstr /i "Apache Maven"
echo        Maven OK

REM 3. Build
echo [3/4] Building project...
cd /d "%~dp0"
call mvn clean package -DskipTests
if %errorlevel% neq 0 (
    echo [ERROR] Build failed!
    pause
    exit /b 1
)
echo        Build SUCCESS!

REM 4. Deploy instructions
echo [4/4] Deploy instructions
echo.
echo  ======================================
echo   Next Steps:
echo  ======================================
echo   1. Run SQL scripts:
echo      - sql\schema.sql
echo      - sql\init-data.sql
echo   2. Config database in:
echo      src\main\resources\jdbc.properties
echo   3. Copy WAR to Tomcat:
echo      target\lost-found-1.0.0.war
echo      --^> Tomcat\webapps\
echo   4. Start Tomcat: bin\startup.bat
echo   5. Open browser:
echo      http://localhost:8080/lost-found/
echo.
echo   Admin: http://localhost:8080/lost-found/pages/admin/login.html
echo   Account: admin / admin123
echo  ======================================
echo.
pause