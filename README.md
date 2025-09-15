# Multi-Tenant SaaS Notes App (Spring Boot + HTML/JS Frontend)

## Approach
- **Backend:** Java Spring Boot with JWT authentication, tenant isolation in memory.
- **Frontend:** Simple HTML + CSS + JavaScript.

## Test Accounts (password = password)
- admin@acme.test (Admin, tenant: Acme)
- user@acme.test (Member, tenant: Acme)
- admin@globex.test (Admin, tenant: Globex)
- user@globex.test (Member, tenant: Globex)

## Plans
- Free: Max 3 notes per tenant.
- Pro: Unlimited notes (upgrade via `POST /tenants/{slug}/upgrade` by admin).

## Endpoints
- GET /health
- POST /auth/login
- CRUD: /notes
- POST /tenants/{slug}/upgrade

## Running Backend
```bash
cd backend
./mvnw spring-boot:run
```
(Used port: 8082)

## Running Frontend
Open `frontend/index.html` in your browser.
