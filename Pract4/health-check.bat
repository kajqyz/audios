@echo off
echo ========================================
echo    MusicCloud Services Health Check
echo ========================================
echo.

echo Checking Eureka Server (Port 8761)...
curl -s http://localhost:8761/actuator/health > nul 2>&1
if %errorlevel% == 0 (
    echo ✅ Eureka Server: RUNNING
) else (
    echo ❌ Eureka Server: NOT RUNNING
)

echo Checking Config Server (Port 8888)...
curl -s http://localhost:8888/actuator/health > nul 2>&1
if %errorlevel% == 0 (
    echo ✅ Config Server: RUNNING
) else (
    echo ❌ Config Server: NOT RUNNING
)

echo Checking API Gateway (Port 8080)...
curl -s http://localhost:8080/actuator/health > nul 2>&1
if %errorlevel% == 0 (
    echo ✅ API Gateway: RUNNING
) else (
    echo ❌ API Gateway: NOT RUNNING
)

echo Checking User Service (Port 8082)...
curl -s http://localhost:8082/api/users/stats > nul 2>&1
if %errorlevel% == 0 (
    echo ✅ User Service: RUNNING
) else (
    echo ❌ User Service: NOT RUNNING
)

echo Checking Catalog Service (Port 8083)...
curl -s http://localhost:8083/api/catalog/stats > nul 2>&1
if %errorlevel% == 0 (
    echo ✅ Catalog Service: RUNNING
) else (
    echo ❌ Catalog Service: NOT RUNNING
)

echo Checking Music Cloud Service (Port 8081)...
curl -s http://localhost:8081/actuator/health > nul 2>&1
if %errorlevel% == 0 (
    echo ✅ Music Cloud Service: RUNNING
) else (
    echo ❌ Music Cloud Service: NOT RUNNING
)

echo.
echo ========================================
echo    Service URLs:
echo ========================================
echo 🌐 Main Application: http://localhost:8080
echo 📊 Eureka Dashboard: http://localhost:8761
echo 🔧 Config Server: http://localhost:8888/actuator/health
echo 👤 User Service: http://localhost:8082/api/users/stats
echo 🎵 Catalog Service: http://localhost:8083/api/catalog/stats
echo 🎶 Music Cloud Service: http://localhost:8081
echo.
pause
