@echo off
REM ===========================================
REM Abhash Full Stack Application Stop Script (Windows)
REM ===========================================

echo.
echo 🛑 Stopping Abhash Full Stack Application...
echo =============================================
echo.

REM Kill processes on specific ports
echo Stopping services...

REM Find and kill processes on ports
for %%p in (2001 8001 8002 8003 8004 3000) do (
    for /f "tokens=5" %%a in ('netstat -aon ^| findstr :%%p ^| findstr LISTENING 2^>nul') do (
        echo Stopping process on port %%p (PID: %%a)
        taskkill /F /PID %%a 2>nul
    )
)

REM Also kill any Java processes related to Spring Boot
taskkill /F /IM java.exe /FI "WINDOWTITLE eq mvnw*" 2>nul

REM Kill node processes
taskkill /F /IM node.exe 2>nul

echo.
echo =============================================
echo ✓ All services stopped!
echo =============================================
echo.

pause
