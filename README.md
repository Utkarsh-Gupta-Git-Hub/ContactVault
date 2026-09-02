<div align="center">

# 📇 ContactVault

**A full-stack, cloud-ready contact management platform built with Spring Boot**
*Secure auth → Manage contacts → Store images in the cloud — a complete CRUD web app done right.*

![Java](https://img.shields.io/badge/Java-21-orange?logo=openjdk)
![Spring Boot](https://img.shields.io/badge/Spring%20Boot-3.2.5-brightgreen?logo=springboot)
![Spring Security](https://img.shields.io/badge/Spring%20Security-OAuth2%20%2B%20Auth-6DB33F?logo=springsecurity)
![MySQL](https://img.shields.io/badge/MySQL-Database-blue?logo=mysql)
![Thymeleaf](https://img.shields.io/badge/Thymeleaf-View%20Layer-005F0F?logo=thymeleaf)
![Cloudinary](https://img.shields.io/badge/Cloudinary-Image%20Storage-3448C5?logo=cloudinary)
![License](https://img.shields.io/badge/License-MIT-lightgrey)

</div>

---

## 📌 Overview

**ContactVault** is a full-stack Spring Boot web application for securely storing and managing personal contacts in the cloud. It goes beyond a basic CRUD demo by implementing a complete user lifecycle — registration, email verification, login/logout, and OAuth2 social login — alongside a full contact management module with image uploads, search, pagination, and a REST API.

> **Why this project matters:** It demonstrates end-to-end ownership of a traditional server-rendered web application — authentication and authorization, transactional email flows, third-party cloud storage integration, and clean layered architecture (controller → service → repository) — the exact backend fundamentals most fintech, SaaS, and enterprise teams look for.

---

## ✨ Features

- 🔐 **Authentication & Authorization** — Registration, login, logout, and Spring Security-backed access control
- 📧 **Email Verification Flow** — New users are verified via email before gaining full access
- 🌐 **OAuth2 Social Login** — Sign in with third-party providers, no password required
- 👤 **Profile Management** — Dashboard and profile editing for logged-in users
- 📇 **Full Contact CRUD** — Add, view, update, delete, and search contacts
- 🔍 **Search, Pagination & Sorting** — Efficiently browse large contact lists
- 🖼️ **Cloud Image Uploads** — Contact photos are uploaded and served via **Cloudinary**, not stored locally
- 🧩 **Public Marketing Pages** — Home, About, Services, and Contact pages for a complete site experience
- 🔌 **REST API Endpoint** — Contact data is also exposed programmatically, not just through the web UI

---

## 🏗️ Architecture

The application follows a classic **layered MVC architecture**, keeping concerns cleanly separated:

```
Controller Layer   → Handles HTTP requests, form submissions, page routing
      ↓
Service Layer      → Business logic (verification, image upload, contact ops)
      ↓
Repository Layer   → Spring Data JPA repositories
      ↓
MySQL Database     → Persistent storage for users & contacts

                     Cloudinary → Contact profile images (external cloud store)
                     SMTP       → Transactional email for verification
```

---

## 🚀 Tech Stack

| Layer | Technology |
|---|---|
| Language | Java 21 |
| Framework | Spring Boot 3.2.5 |
| Security | Spring Security (form login + OAuth2) |
| Persistence | Spring Data JPA |
| Database | MySQL |
| View Layer | Thymeleaf |
| Image Storage | Cloudinary |
| Email | SMTP (verification flow) |
| Build Tool | Maven (with Maven Wrapper) |

---

## 📂 Project Structure

```
src/main/java/com/scm/
├── controllers/    # MVC controllers — routing & request handling
├── entities/       # JPA entities — User, Contact, etc.
├── forms/          # Form-backing objects for validation
├── services/       # Business logic layer
└── repsitories/    # Spring Data JPA repository interfaces

src/main/resources/
├── templates/      # Thymeleaf views
└── static/         # CSS, JavaScript, images
```

---

## ⚙️ Getting Started

### Prerequisites

- Java 21
- Maven 3.9+ (or the included Maven Wrapper)
- A running MySQL instance
- Cloudinary account credentials
- SMTP credentials for sending verification emails

### 1. Configure Environment

Update `src/main/resources/application.properties` (or `application-dev.properties`) with your own values for:

- Database URL, username, and password
- Mail server (SMTP) settings
- Cloudinary API credentials
- OAuth2 client ID/secret (if using social login)

### 2. Run the App

```bash
./mvnw spring-boot:run
```

On Windows:

```bash
mvnw.cmd spring-boot:run
```

On first run, a default admin account is seeded automatically:

| Field | Value |
|---|---|
| Email | `admin@gmail.com` |
| Password | `admin` |

> ⚠️ Change these credentials immediately in any non-local environment.

### 3. Build for Production

```bash
./mvnw clean package
```

---

## 🛣️ Roadmap

- [ ] Externalize the seeded admin credentials via environment variables
- [ ] Add integration tests for the auth and contact CRUD flows
- [ ] Add OpenAPI/Swagger documentation for the REST endpoint
- [ ] Add rate limiting on login/verification endpoints
- [ ] Migrate configuration secrets out of tracked property files

---

## 🎯 What This Project Demonstrates

- Building a **complete authentication system** from scratch: registration, verification, login, and OAuth2
- Structuring a Spring Boot app with a **clean, layered architecture**
- Integrating **third-party cloud services** (Cloudinary for storage, SMTP for email) into a real workflow
- Implementing **search, pagination, and sorting** over relational data
- Exposing both a **server-rendered UI (Thymeleaf)** and a **REST API** from the same application

---

## 👤 Author

**Utkarsh Gupta**
Backend Developer | Java & Spring Boot

---

## 📄 License

This project is available under the [MIT License](LICENSE).
