@echo off
echo Starting API Gateway...
java -jar target/pr3-0.0.1-SNAPSHOT.jar --spring.profiles.active=gateway --spring.config.name=application-gateway
pause
