@echo off
REM ===========================================
REM Abhash Full Stack Application Startup Script (Windows)
REM ===========================================

echo.
echo 🚀 Starting Abhash Full Stack Application...
echo =============================================
echo.

set SCRIPT_DIR=%~dp0

REM Create logs directory
if not exist "%SCRIPT_DIR%logs" mkdir "%SCRIPT_DIR%logs"

echo [1/6] Starting UserMS on port 8001...
cd /d "%SCRIPT_DIR%backend\UserMS"
start /B cmd /c "mvnw.cmd spring-boot:run > %SCRIPT_DIR%logs\userms.log 2>&1"
timeout /t 5 /nobreak > nul

echo [2/6] Starting ContentMS on port 8002...
cd /d "%SCRIPT_DIR%backend\ContentMS"
start /B cmd /c "mvnw.cmd spring-boot:run > %SCRIPT_DIR%logs\contentms.log 2>&1"
timeout /t 5 /nobreak > nul

echo [3/6] Starting NetworkMS on port 8003...
cd /d "%SCRIPT_DIR%backend\NetworkMS"
start /B cmd /c "mvnw.cmd spring-boot:run > %SCRIPT_DIR%logs\networkms.log 2>&1"
timeout /t 5 /nobreak > nul

echo [4/6] Starting RecruitmentMS on port 8004...
cd /d "%SCRIPT_DIR%backend\RecruitmentMS"
start /B cmd /c "mvnw.cmd spring-boot:run > %SCRIPT_DIR%logs\recruitmentms.log 2>&1"
timeout /t 10 /nobreak > nul

echo [5/6] Starting Gateway on port 2001...
cd /d "%SCRIPT_DIR%backend\GatewayMS"
start /B cmd /c "mvnw.cmd spring-boot:run > %SCRIPT_DIR%logs\gateway.log 2>&1"
timeout /t 10 /nobreak > nul

echo [6/6] Starting Frontend on port 3000...
cd /d "%SCRIPT_DIR%frontend"
call npm install
start /B cmd /c "npm start > %SCRIPT_DIR%logs\frontend.log 2>&1"

echo.
echo =============================================
echo 🎉 All services are starting!
echo =============================================
echo.
echo Service URLs:
echo   - Frontend:      http://localhost:3000
echo   - API Gateway:   http://localhost:2001
echo   - UserMS:        http://localhost:8001
echo   - ContentMS:     http://localhost:8002
echo   - NetworkMS:     http://localhost:8003
echo   - RecruitmentMS: http://localhost:8004
echo.
echo Logs are available in: %SCRIPT_DIR%logs\
echo.
echo To stop all services, run: stop-all.bat
echo.

REM Wait a bit then open browser
timeout /t 20 /nobreak > nul
start http://localhost:3000

pause
