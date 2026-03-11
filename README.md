# BlogSite — Full-Stack (Spring Boot Microservices + React)

## Services & Ports
- api-gateway: 8080
- auth-service: 8081
- blog-command-service: 8082 (MySQL)
- blog-query-service: 8083 (MySQL)
- frontend: 3000

## Quick start
1. Start MySQL via docker-compose:
   ```bash
   docker compose up -d mysql
   ```
2. Start services (each in its folder):
   ```bash
   mvn spring-boot:run
   ```
3. Frontend:
   ```bash
   cd frontend
   npm install
   npm start
   ```

**Gateway base URL:** http://localhost:8080/api/v1.0/blogsite
