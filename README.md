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

## ScrennShots

<img width="1920" height="1020" alt="Screenshot 2026-04-16 200059" src="https://github.com/user-attachments/assets/2543a2eb-cb37-4b41-8026-6759044aac0b" />

<img width="1920" height="1020" alt="Screenshot 2026-04-16 200111" src="https://github.com/user-attachments/assets/1aea68ec-0d86-44de-976e-457628e9f7ae" />

<img width="1920" height="1020" alt="image" src="https://github.com/user-attachments/assets/b3b66d32-655a-423a-a619-149ec0368ad8" />



