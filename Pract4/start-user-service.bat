@echo off
echo Starting User Service...
java -jar target/pr3-0.0.1-SNAPSHOT.jar --spring.profiles.active=user-service --spring.config.name=application-user-service
pause