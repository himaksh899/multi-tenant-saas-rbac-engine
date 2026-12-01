<div align="center">

![header](https://capsule-render.vercel.app/api?type=waving&color=gradient&height=200&section=header&text=Multi-Tenant%20SaaS%20%26%20RBAC%20Engine&fontSize=34&fontColor=ffffff&animation=fadeIn&fontAlignY=36&desc=One%20backend.%20Many%20companies.%20Zero%20data%20mix-ups.&descAlignY=56&descSize=15)

[![Typing SVG](https://readme-typing-svg.demolab.com?font=Fira+Code&size=20&pause=1200&color=7C6CF0&center=true&vCenter=true&width=650&lines=Multi-Tenant+Architecture;Tenant-Scoped+Login;BCrypt+Password+Security;Java+25+%2B+Spring+Boot+4.2)](https://git.io/typing-svg)

![Java](https://img.shields.io/badge/Java_25-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Spring Boot](https://img.shields.io/badge/Spring_Boot_4.2-6DB33F?style=for-the-badge&logo=springboot&logoColor=white)
![PostgreSQL](https://img.shields.io/badge/PostgreSQL_16-316192?style=for-the-badge&logo=postgresql&logoColor=white)
![Docker](https://img.shields.io/badge/Docker-2496ED?style=for-the-badge&logo=docker&logoColor=white)
![Maven](https://img.shields.io/badge/Maven-C71A36?style=for-the-badge&logo=apachemaven&logoColor=white)

</div>

## 📖 About

A backend application that serves many companies (tenants) from one system, while keeping every company's data completely separate. Each user belongs to one tenant and has a role — **Admin, Manager or User** — that decides what they can do.

Built to learn and demonstrate production-style backend patterns: tenant isolation, BCrypt password hashing, and JWT-based authentication with role-based access control (in progress).

## ✅ What works today

- 🏢 **Tenant and User model** with a per-tenant unique email rule — the same email can exist in different tenants, never twice in one tenant
- 📝 **POST /api/auth/register-tenant** — registers a new company and its first Admin in one call. The password is stored only as a BCrypt hash. A duplicate company name gets a unique slug (`sharma-traders`, `sharma-traders-2`)
- 🔐 **POST /api/auth/login** — tenant-scoped login with slug + email + password. The password is verified with BCrypt `matches()`. Every failure returns the same generic **401**, so the reply never reveals which part was wrong

## 🔌 API examples

**Register a tenant**
```json
POST /api/auth/register-tenant
{ "companyName": "Sharma Traders", "adminName": "Ravi Sharma", "email": "ravi@sharma.com", "password": "secret123" }
```

**Login**
```json
POST /api/auth/login
{ "slug": "sharma-traders", "email": "ravi@sharma.com", "password": "secret123" }
```

## 🚀 How to run

1. Start the database: `docker compose up -d` (PostgreSQL, host port 5433)
2. Run `MultitenantApplication` (port 8080)

## 🗺️ Roadmap

- 🔑 JWT authentication and role-based access control
- 📂 Projects CRUD with tenant isolation tests
- 📄 Pagination, one standard error format, Swagger UI
- ♻️ Refresh tokens and permission-based RBAC
- 🤖 Permission-aware AI assistant (Spring AI + Ollama, runs locally)

<div align="center">

![footer](https://capsule-render.vercel.app/api?type=waving&color=gradient&height=120&section=footer)

</div>
