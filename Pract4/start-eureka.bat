@echo off
echo Starting Eureka Server...
java -jar target/pr3-0.0.1-SNAPSHOT.jar --spring.profiles.active=eureka --spring.config.name=application-eureka
pause
