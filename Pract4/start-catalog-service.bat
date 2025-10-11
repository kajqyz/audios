@echo off
echo Starting Catalog Service...
java -jar target/pr3-0.0.1-SNAPSHOT.jar --spring.profiles.active=catalog-service --spring.config.name=application-catalog-service
pause
