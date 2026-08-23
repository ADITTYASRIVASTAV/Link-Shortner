##  A production-grade URL shortening platform with real-time click analytics, browser/device tracking, QR code generation, and multi-strategy authentication — built with Spring Boot and React 19.

 ##  Table of Contents
- [Problem Statement](#-problem-statement)
- [Features](#-features)
- [Tech Stack](#-tech-stack)
- [Architecture](#-architecture)
- [API Reference](#-api-reference)
- [Screenshots](#-screenshots)
- [Getting Started](#-getting-started)
- [Environment Variables](#-environment-variables)
- [Project Structure](#-project-structure)


##  Problem Statement

Long, unreadable URLs are hard to share, track, or manage. **LinkLytics** solves this by:
- Converting long URLs into short, branded, memorable links
- Providing real-time analytics on who clicked, from which browser/device
- Enabling QR code generation for offline/print sharing
- Securing all operations with enterprise-grade authentication

##  Features
### Authentication & Security
- **Email/Password Registration** with OTP email verification
- **JWT-based login** with secure token management
- **OAuth2 Social Login** — Google & GitHub
- **Forgot Password** via OTP email verification with time-bound token invalidation
- Spring Security-protected routes on all APIs

###  URL Management
- Shorten any long URL instantly
- **Custom slug** — define your own short URL name (e.g. `/my-link`)
- Automatic redirect on short URL access
- View, manage, and delete your URLs from dashboard
- QR Code generation (PNG + Base64) for every short URL

###  Analytics Dashboard
- **Total click count** per URL
- **Browser detection** — Chrome, Firefox, Edge, Safari, Mobile
- **Device tracking** — Desktop vs Mobile
- Per-URL detailed engagement view
- Real-time updates on every redirect

##  Tech Stack

### Backend
| Technology | Purpose |
|------------|---------|
| Java 21 | Core language |
| Spring Boot 3+ | Application framework |
| Spring Security | Authentication & authorization |
| Spring Data JPA | ORM & database operations |
| Spring REST API | RESTful endpoint design |
| JWT (jjwt) | Stateless session management |
| OAuth2 Client | Google & GitHub social login |
| JavaMailSender | OTP email delivery |
| ZXing (QR Code) | QR code generation |
| PostgreSQL | Relational database |
| Lombok | Boilerplate reduction |


### Frontend
| Technology | Purpose |
|------------|---------|
| React 19 | UI framework |
| JavaScript (ES6+) | Core language |
| Redux Toolkit | Global state management |
| React Router v6 | Client-side routing |
| Tailwind CSS | Utility-first styling |


##  Architecture

```
┌─────────────────────────────────────────────────┐
│                  React 19 Frontend               │
│         Redux Toolkit + React Router v6          │
└──────────────────────┬──────────────────────────┘
                       │ HTTP / REST
┌──────────────────────▼──────────────────────────┐
│              Spring Boot Backend                 │
│                                                  │
│  ┌──────────┐  ┌──────────┐  ┌───────────────┐  │
│  │   Auth   │  │   URL    │  │   Analytics   │  │
│  │Controller│  │Controller│  │   Controller  │  │
│  └──────────┘  └──────────┘  └───────────────┘  │
│                                                  │
│  ┌──────────┐  ┌──────────┐  ┌───────────────┐  │
│  │   OTP    │  │  QRCode  │  │   Redirect    │  │
│  │Controller│  │Controller│  │   Controller  │  │
│  └──────────┘  └──────────┘  └───────────────┘  │
│                                                  │
│         Spring Security + JWT + OAuth2           │
└──────────────────────┬──────────────────────────┘
                       │
┌──────────────────────▼──────────────────────────┐
│                  PostgreSQL                      │
└─────────────────────────────────────────────────┘
```

---

##  API Reference

###  Auth APIs — `/api/auth`

| Method | Endpoint | Description | Auth Required |
|--------|----------|-------------|---------------|
| POST | `/api/auth/register` | Register new user | NO |
| POST | `/api/auth/Login` | Login with email/password | NO |
| POST | `/api/auth/reset-password` | Reset password with OTP | NO |
| GET | `/api/auth/oauth2/success` | OAuth2 login success callback | NO |

### OTP APIs — `/api/otp`

| Method | Endpoint | Description | Auth Required |
|--------|----------|-------------|---------------|
| POST | `/api/otp/send` | Send OTP to email | NO |
| POST | `/api/otp/verify` | Verify OTP | NO |

###  OTP APIs — `/api/otp`

| Method | Endpoint | Description | Auth Required |
|--------|----------|-------------|---------------|
| POST | `/api/otp/send` | Send OTP to email | NO |
| POST | `/api/otp/verify` | Verify OTP | NO |

###  URL APIs — `/api/urls`

| Method | Endpoint | Description | Auth Required |
|--------|----------|-------------|---------------|
| POST | `/api/urls/CreateUrl` | Create new short URL | YES |
| GET | `/api/urls/GetMyUrl` | Get all URLs of logged-in user | YES |
| GET | `/api/urls/GetUrlById/{id}` | Get URL by ID | YES |
| DELETE | `/api/urls/{id}` | Delete a URL | YES |


### Analytics APIs — `/api/analytics`

| Method | Endpoint | Description | Auth Required |
|--------|----------|-------------|---------------|
| GET | `/api/analytics/urls/{shortCode}` | Get click analytics for a URL | YES |

###  QR Code APIs — `/api/qrcode`

| Method | Endpoint | Description | Auth Required |
|--------|----------|-------------|---------------|
| GET | `/api/qrcode/{shortCode}` | Get QR code as PNG image | YES |
| GET | `/api/qrcode/{shortCode}/base64` | Get QR code as Base64 string | YES |

###  Redirect

| Method | Endpoint | Description | Auth Required |
|--------|----------|-------------|---------------|
| GET | `/{shortCode}` | Redirect to original URL + track click | NO |

**Total: 14 REST APIs across 6 Controllers**

---

## Screenshots

> Add screenshots inside a `/screenshots` folder in the root of your project.
> Then replace the placeholder comments below with actual image paths.

---
### 1. Landing / Home Page
![alt text](<Screenshot 2026-08-23 175950.png>)

![alt text](<Screenshot 2026-08-23 180042.png>)

### 2. Register Page
![alt text](<Screenshot 2026-08-23 180115.png>)

![alt text](<Screenshot 2026-08-23 181124.png>)

### 3. OTP Verification
![alt text](<Screenshot 2026-08-23 182631.png>)

![alt text](<Screenshot 2026-08-23 181105.png>)

### 4. Login Page
![alt text](<Screenshot 2026-08-23 190918.png>)

### 5. Dashboard — URL List
![alt text](<Screenshot 2026-08-23 180507.png>)

![alt text](<Screenshot 2026-08-23 180729.png>)

### 6. Create Short URL
![alt text](<Screenshot 2026-08-23 191148.png>)

![alt text](<Screenshot 2026-08-23 180934.png>)

### 7. Analytics View
![alt text](<Screenshot 2026-08-23 180640.png>)

### 8. QR Code Modal
![alt text](<Screenshot 2026-08-23 180826.png>)

### 9. Forgot Password Flow
![alt text](<Screenshot 2026-08-23 181037.png>)

---


## Getting Started

### Prerequisites
- Java 21+
- Node.js 18+
- PostgreSQL
- Maven

### Backend Setup

```bash
# 1. Clone the repo
git clone https://github.com/yourusername/linklytics.git
cd linklytics/backend

# 2. Configure environment variables (see below)

# 3. Run the application
./mvnw spring-boot:run
```

### Frontend Setup

```bash
cd linklytics/frontend

# Install dependencies
npm install

# Start dev server
npm run dev
```

---

##  Environment Variables

Create `application.properties` or `application.yml` in `/src/main/resources/`:

```properties
# Database
spring.datasource.url=jdbc:postgresql://localhost:5432/linklytics
spring.datasource.username=your_db_user
spring.datasource.password=your_db_password

# JWT
app.jwt.secret=your_jwt_secret_key
app.jwt.expiration=86400000

# App Base URL
app.base-url=http://localhost:8080

# Mail (Gmail example)
spring.mail.host=smtp.gmail.com
spring.mail.port=587
spring.mail.username=your_email@gmail.com
spring.mail.password=your_app_password
spring.mail.properties.mail.smtp.auth=true
spring.mail.properties.mail.smtp.starttls.enable=true

# OAuth2 - Google
spring.security.oauth2.client.registration.google.client-id=your_google_client_id
spring.security.oauth2.client.registration.google.client-secret=your_google_client_secret

# OAuth2 - GitHub
spring.security.oauth2.client.registration.github.client-id=your_github_client_id
spring.security.oauth2.client.registration.github.client-secret=your_github_client_secret
```

---

## Project Structure

```
linklytics/
├── backend/
│   └── src/main/java/com/Aditya/LinkShortnerApp/
│       ├── Controller/
│       │   ├── AuthController.java
│       │   ├── OtpController.java
│       │   ├── UrlController.java
│       │   ├── AnalyticsController.java
│       │   ├── QrCodeController.java
│       │   └── RedirectController.java
│       ├── Service/
│       ├── Repository/
│       ├── Entity/
│       ├── DTO/
│       ├── Security/
│       └── Exception/
│
├── frontend/
│   └── src/
│       ├── components/
│       ├── pages/
│       ├── store/         ← Redux Toolkit
│       ├── routes/        ← React Router
│       └── utils/
│
└── screenshots/           ← 📸 Add screenshots here
    ├── banner.png
    ├── landing-page.png
    ├── dashboard-urls.png
    └── ...
```

---

## Author

**Aditya Srivastava **
- GitHub: [@yourusername](https://github.com/yourusername)
- LinkedIn: [linkedin.com/in/yourprofile](https://linkedin.com/in/yourprofile)

---

## 📄 License

This project is licensed under the MIT License.
