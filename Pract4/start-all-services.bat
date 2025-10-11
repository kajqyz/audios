@echo off
echo ========================================
echo    MusicCloud Microservices Startup
echo ========================================
echo.

echo Step 1: Starting Eureka Server (Port 8761)...
start "Eureka Server" cmd /k "java -jar target/pr3-0.0.1-SNAPSHOT.jar --spring.profiles.active=eureka --spring.config.name=application-eureka"
timeout /t 10 /nobreak > nul

echo Step 2: Starting Config Server (Port 8888)...
start "Config Server" cmd /k "java -jar target/pr3-0.0.1-SNAPSHOT.jar --spring.profiles.active=config --spring.config.name=application"
timeout /t 10 /nobreak > nul

echo Step 3: Starting API Gateway (Port 8080)...
start "API Gateway" cmd /k "java -jar target/pr3-0.0.1-SNAPSHOT.jar --spring.profiles.active=gateway --spring.config.name=application-gateway"
timeout /t 10 /nobreak > nul

echo Step 4: Starting User Service (Port 8082)...
start "User Service" cmd /k "java -jar target/pr3-0.0.1-SNAPSHOT.jar --spring.profiles.active=user-service --spring.config.name=application-user-service"
timeout /t 5 /nobreak > nul

echo Step 5: Starting Catalog Service (Port 8083)...
start "Catalog Service" cmd /k "java -jar target/pr3-0.0.1-SNAPSHOT.jar --spring.profiles.active=catalog-service --spring.config.name=application-catalog-service"
timeout /t 5 /nobreak > nul

echo Step 6: Starting Main Music Cloud Service (Port 8081)...
start "Music Cloud Service" cmd /k "java -jar target/pr3-0.0.1-SNAPSHOT.jar --spring.profiles.active=microservice --spring.config.name=application-microservice"

echo.
echo ========================================
echo    All services started successfully!
echo ========================================
echo.
echo Service URLs:
echo - Eureka Server: http://localhost:8761
echo - Config Server: http://localhost:8888/actuator/health
echo - API Gateway: http://localhost:8080
echo - User Service: http://localhost:8082
echo - Catalog Service: http://localhost:8083
echo - Music Cloud Service: http://localhost:8081
echo.
echo Main Application: http://localhost:8080
echo.
pause
