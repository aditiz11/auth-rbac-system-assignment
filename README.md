# Auth RBAC System (Task Assignment)

##  Features Of this Project
- User Registration & Login (JWT Authentication)
- Role-Based Access Control (USER / ADMIN)
- Secure REST APIs
- Task CRUD APIs
- Global Exception Handling
- Swagger API Documentation
- React Frontend Integration

---

##  Tech Stack Used 
- Backend: Spring Boot
- Security: Spring Security + JWT
- Database: PostgreSQL
- Frontend: React.js
- API Docs: Swagger

---

##  Authentication
- JWT-based authentication
- Token required for protected routes

---

## Roles
- USER → Manage own tasks
- ADMIN → Access all tasks

---

## API Endpoints

### Auth
- POST /api/v1/auth/register
- POST /api/v1/auth/login

### Tasks
- GET /api/v1/tasks
- POST /api/v1/tasks
- PUT /api/v1/tasks/{id}
- DELETE /api/v1/tasks/{id}

---

## Run Backend

```bash
mvn spring-boot:run
```
## Run Frontend

```bash
npm install
npm start
````
## Swagger Docs

http://localhost:8080/swagger-ui/index.html

