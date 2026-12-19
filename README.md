<<<<<<< HEAD
# RozgarDirect — Fresh Local Project
Indeed-inspired daily-wage employment marketplace.

## Requirements
JDK 17+, Maven 3.8+, Node.js 18+, npm. No SQL/NoSQL server required.

## Run backend (Terminal 1)
```powershell
cd backend
mvn spring-boot:run
```
Spring Boot: http://localhost:8080
JSON data is automatically created in `backend/data/`.

## Run frontend (Terminal 2)
```powershell
cd frontend
npm install
npm run dev
```
Open http://localhost:5173

## Features
- Worker/employer registration and login, JWT + BCrypt
- Worker profile, skills, experience, expected daily/hourly/monthly wages
- Employer job posting and management
- Job search and category/location filters
- Worker discovery and wage filters
- Job applications, duplicate application prevention, shortlist/hire/reject
- Direct work offers, accept/reject, notifications
- Admin overview
- Data persists in JSON files across restarts

## JSON storage
`backend/data/users.json`, `workers.json`, `jobs.json`, `applications.json`, `offers.json`, `notifications.json`.

This is a local college-project MVP. JSON file storage is not suitable for concurrent production workloads. Admin registration is enabled only for local demonstration and must be disabled before deployment. JWT is stored in localStorage for this local demo.


## Input focus / registration note
The React form fields are defined at module scope so typing does not remount inputs after every character. Search bars are rendered as helpers to preserve cursor focus. Create account switches to the registration form and submits to `POST /api/auth/register`.
=======
# RozgarDirect

RozgarDirect is an Indeed-inspired daily-wage employment marketplace connecting workers and employers.

## Tech stack
- Frontend: React, Vite, Lucide
- Backend: Java 17, Spring Boot 3, Spring Security, JWT, BCrypt
- Data: JSON file storage (MVP/demo implementation)

## Features
- Worker and employer registration and login
- Worker profiles, skills, experience and wage preferences
- Employer job posting and management
- Job search with category and location filters
- Worker discovery and wage filters
- Job applications with duplicate-application prevention
- Shortlist, hire and reject workflows
- Direct work offers and notifications
- Admin overview

## Run locally
Requirements: JDK 17+, Maven 3.8+, Node.js 18+ and npm.

### Backend
```bash
cd backend
mvn spring-boot:run
```

### Frontend
```bash
cd frontend
npm ci
npm run dev
```

## Deployment
A Render Blueprint and root multi-stage Dockerfile are included. The frontend is served by Spring Boot and calls same-origin `/api` routes. The included free Render configuration has ephemeral storage; JSON data may be lost on restart. For production, migrate to PostgreSQL and review authentication/authorization.

The sample JSON files are intentionally empty; no test accounts or user data are committed.
>>>>>>> origin/main
