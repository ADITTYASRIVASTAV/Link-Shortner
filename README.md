# Linklytics

Linklytics is a full-stack URL shortening and link management application that converts long URLs into short, shareable URLs. Users can create custom short URLs, track link usage, view link analytics, generate QR codes, and securely manage their accounts.

## Features

* Convert long URLs into short URLs
* Create custom names/aliases for short URLs
* Redirect short URLs to the original destination
* Support links to websites, pages, images, and other valid URLs
* Track the number of times a short URL is used
* Dashboard for URL and link analytics
* Track browser/platform information such as Chrome, Firefox, mobile, etc.
* Generate QR codes for short URLs
* JWT-based authentication and authorization
* User registration and login
* Email OTP verification during registration
* Forgot password functionality using email OTP
* Google OAuth 2.0 authentication
* GitHub OAuth 2.0 authentication
* Modern responsive frontend
* REST API based backend

## Tech Stack

### Backend

* Java
* Spring Boot
* Spring Security
* JWT
* Spring REST API
* Spring Data JPA
* MySQL
* JavaMailSender
* OAuth 2.0
* Postman

### Frontend

* React 19
* React Router
* Redux
* Axios
* Tailwind CSS
* Modern Responsive UI/UX

## Project Architecture

```text
Linklyticks-project/
│
├── Linklytics-Backend/
│   │
│   └── LinkShortnerApp/
│       │
│       ├── src/
│       │   ├── main/
│       │   │   │
│       │   │   ├── java/
│       │   │   │   └── com/
│       │   │   │       └── Aditya/
│       │   │   │           └── LinkShortnerApp/
│       │   │   │               │
│       │   │   │               ├── Configuration/
│       │   │   │               │
│       │   │   │               ├── Controller/
│       │   │   │               │
│       │   │   │               ├── DTO/
│       │   │   │               │
│       │   │   │               ├── Entity/
│       │   │   │               │
│       │   │   │               ├── Enums/
│       │   │   │               │
│       │   │   │               ├── Exception/
│       │   │   │               │
│       │   │   │               ├── Repository/
│       │   │   │               │
│       │   │   │               ├── SecurityOauthJWT/
│       │   │   │               │
│       │   │   │               ├── Service/
│       │   │   │               │
│       │   │   │               ├── ServiceImpl/
│       │   │   │               │
│       │   │   │               ├── Utility/
│       │   │   │               │
│       │   │   │               └── LinkShortnerAppApplication.java
│       │   │   │
│       │   │   └── resources/
│       │   │       ├── static/
│       │   │       ├── templates/
│       │   │       └── application.yml
│       │   │
│       │   └── test/
│       │
│       └── pom.xml
│
├── Linklytics-Frontend/
│   │
│   ├── public/
│   │
│   ├── src/
│   │   │
│   │   ├── assets/
│   │   ├── components/
│   │   ├── pages/
│   │   ├── layouts/
│   │   ├── routes/
│   │   ├── redux/
│   │   │   ├── store/
│   │   │   └── slices/
│   │   ├── services/
│   │   ├── hooks/
│   │   ├── utils/
│   │   ├── App.jsx
│   │   └── main.jsx
│   │
│   ├── package.json
│   └── ...
│
└── README.md
```

## Backend Package Responsibilities

```text
Configuration
    Application and framework configuration

Controller
    REST API endpoints

DTO
    Data Transfer Objects for API requests and responses

Entity
    JPA database entities

Enums
    Application-specific enumerations

Exception
    Custom exceptions and exception handling

Repository
    Database access using Spring Data JPA

SecurityOauthJWT
    JWT security and OAuth 2.0 authentication

Service
    Service interfaces and business logic contracts

ServiceImpl
    Service implementations and business logic

Utility
    Reusable utility classes and helper functionality
```

## Frontend Structure

```text
src/
│
├── assets/
│   └── Images, icons and other frontend assets
│
├── components/
│   └── Reusable UI components
│
├── pages/
│   └── Application pages and screens
│
├── layouts/
│   └── Common application layouts
│
├── routes/
│   └── React Router configuration
│
├── redux/
│   ├── store/
│   │   └── Redux store configuration
│   └── slices/
│       └── Redux state slices
│
├── services/
│   └── Axios API services
│
├── hooks/
│   └── Custom React hooks
│
├── utils/
│   └── Frontend utility functions
│
├── App.jsx
└── main.jsx
```

## Authentication

Linklytics provides multiple authentication mechanisms:

```text
User Registration
       │
       ▼
Email OTP Verification
       │
       ▼
Account Activated
       │
       ▼
Login
       │
       ▼
JWT Authentication
```

OAuth 2.0 authentication is also available through:

```text
Google OAuth 2.0
GitHub OAuth 2.0
```

## Password Recovery

```text
Forgot Password
       │
       ▼
Enter Email
       │
       ▼
OTP Sent to Email
       │
       ▼
Verify OTP
       │
       ▼
Create New Password
       │
       ▼
Password Updated
```

## URL Shortening Flow

```text
Long URL
   │
   ▼
Create Short URL
   │
   ▼
Optional Custom Alias
   │
   ▼
Short URL Generated
   │
   ▼
User Opens Short URL
   │
   ▼
Redirect to Original URL
```

## Link Analytics

The dashboard provides information about short URLs, including:

* Original URL
* Short URL
* Custom URL name/alias
* Number of URL uses/clicks
* Browser information
* Device/platform information
* Link usage details

## QR Code

Users can generate a QR code associated with their short URL.

```text
Short URL
    │
    ▼
QR Code Generation
    │
    ▼
Scan QR Code
    │
    ▼
Short URL
    │
    ▼
Original URL
```

## API

The backend exposes REST APIs that are consumed by the React frontend using Axios.

Postman can be used to test and verify the backend APIs independently.

## Database

The application uses MySQL with Spring Data JPA and Hibernate for database persistence.

```text
React Frontend
       │
       │ Axios
       ▼
Spring Boot REST API
       │
       │ Spring Data JPA
       ▼
MySQL Database
```

## Security

The application implements:

* JWT authentication
* JWT-based authorization
* Spring Security
* OAuth 2.0
* Google authentication
* GitHub authentication
* Email OTP verification
* Password reset through email OTP

Sensitive credentials and secrets should be provided through environment variables and should not be committed to the repository.

## Running the Backend

```bash
cd Linklytics-Backend/LinkShortnerApp
mvn clean install
mvn spring-boot:run
```

## Running the Frontend

```bash
cd Linklytics-Frontend
npm install
npm run dev
```

## Application Flow

```text
                    ┌──────────────────────┐
                    │   React 19 Frontend  │
                    │ Tailwind + Redux     │
                    └──────────┬───────────┘
                               │
                            Axios
                               │
                               ▼
                    ┌──────────────────────┐
                    │   Spring Boot API    │
                    ├──────────────────────┤
                    │ Spring Security      │
                    │ JWT                  │
                    │ OAuth 2.0            │
                    │ URL Services         │
                    │ Analytics Services   │
                    │ Email/OTP Services   │
                    └──────────┬───────────┘
                               │
                         Spring Data JPA
                               │
                               ▼
                    ┌──────────────────────┐
                    │       MySQL          │
                    └──────────────────────┘
```

## License

This project is developed for learning, portfolio, and development purposes.
