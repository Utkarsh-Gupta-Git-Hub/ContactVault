# ContactVault

ContactVault is a Spring Boot web application for storing and managing contacts in the cloud. It includes user registration and login, email verification, profile management, contact CRUD, contact search, image uploads, and OAuth2 support.

## Features

- User registration, login, and logout
- Email verification flow
- Profile dashboard and profile editing
- Add, view, update, delete, and search contacts
- Contact image upload with Cloudinary
- Pagination and sorting for contact lists
- Public pages for home, about, services, contact, and login
- REST API endpoint for contact data

## Tech Stack

- Java 21
- Spring Boot 3.2.5
- Spring Security
- Spring Data JPA
- Thymeleaf
- MySQL
- Cloudinary
- Mail support for verification flow

## Project Structure

- src/main/java/com/scm - application source code
- src/main/java/com/scm/controllers - MVC controllers
- src/main/java/com/scm/entities - JPA entities
- src/main/java/com/scm/forms - form objects
- src/main/java/com/scm/services - service layer
- src/main/java/com/scm/repsitories - repository layer
- src/main/resources/templates - Thymeleaf views
- src/main/resources/static - CSS, JavaScript, and images

## Prerequisites

- Java 21
- Maven 3.9+ or the included Maven Wrapper
- MySQL database
- Cloudinary account credentials
- SMTP credentials for mail delivery

## Configuration

Update src/main/resources/application.properties or src/main/resources/application-dev.properties with your environment-specific values, including:

- Database URL, username, and password
- Mail server settings
- Cloudinary credentials
- OAuth2 client settings if you are using social login

## Run Locally

```bash
./mvnw spring-boot:run
```

On Windows you can use:

```powershell
mvnw.cmd spring-boot:run
```

The application starts with an admin seed user created automatically if one does not already exist:

- Email: admin@gmail.com
- Password: admin

## Build

```bash
./mvnw clean package
```

## Notes

- The app seeds a default admin account on startup.
- Contact images are stored through Cloudinary rather than locally.
- The README previously contained a canvas link; if you want that preserved, it can be added back under a design or planning section.
