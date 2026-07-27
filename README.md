# 🎟️ Event Management System

A full-stack **REST API** built with **Spring Boot** for managing events, bookings, and users — with JWT security, PDF ticket generation, and async email notifications.

---

## 🚀 Features

- **JWT Authentication** — stateless login with token-based security
- **Role-based Authorization** — only booking owners can cancel their bookings
- **Event Management** — create, update, delete, and search events with pagination
- **Booking System** — seat availability checks, duplicate booking prevention
- **PDF Ticket Generation** — Jasper Reports generates downloadable ticket PDFs on booking
- **Async Email Notifications** — tickets emailed automatically after booking using `@Async`
- **Global Exception Handler** — clean, structured error responses with `@RestControllerAdvice`
- **DTO Pattern** — request/response DTOs with validation, entities never exposed directly
- **N+1 Prevention** — `@EntityGraph` used on paginated queries to avoid lazy loading issues
- **Data Seeding** — preloaded sample data via `CommandLineRunner`

---

## 🛠️ Tech Stack

| Layer | Technology |
|---|---|
| Language | Java 17 |
| Framework | Spring Boot 3 |
| Security | Spring Security + JWT (jjwt 0.11.5) |
| Database | PostgreSQL |
| ORM | Spring Data JPA / Hibernate |
| Validation | Jakarta Validation |
| PDF Generation | Jasper Reports 6.20.0 |
| Email | Spring Mail (JavaMailSender) |
| Boilerplate | Lombok |
| Build Tool | Maven |

---

## 📁 Project Structure

```
src/main/java/com/example/eventms/
├── config/          # Security config, async config
├── controller/      # REST controllers
├── dto/             # Request and Response DTOs
├── entity/          # JPA entities (AppUser, Event, Booking)
├── exception/       # Custom exceptions + GlobalExceptionHandler
├── repository/      # Spring Data JPA repositories
├── security/        # JwtUtil, JwtFilter, CustomUserDetailsService
└── service/         # Business logic
```

---

## 🔗 API Endpoints

### Auth
```
POST   /api/auth/register       → Register new user
POST   /api/auth/login          → Login and receive JWT token
```

### Events
```
GET    /api/events?page=0&size=5    → Get all events (paginated)
GET    /api/events/{id}             → Get event by ID
POST   /api/events                  → Create event (Admin)
PUT    /api/events/{id}             → Update event (Admin)
DELETE /api/events/{id}             → Delete event (Admin)
```

### Bookings
```
POST   /api/bookings/{eventId}          → Book an event
DELETE /api/bookings/{bookingId}        → Cancel booking (owner only)
GET    /api/bookings/my-bookings        → Get my bookings (paginated)
GET    /api/bookings/{bookingId}/ticket → Download PDF ticket
```

---

## ⚙️ Setup & Run

### Prerequisites
- Java 17+
- Maven
- PostgreSQL
- Gmail account with App Password (for email)

### Steps

**1. Clone the repository**
```bash
git clone https://github.com/yourusername/event-management-system.git
cd event-management-system
```

**2. Configure `application.properties`**
```properties
# Database
spring.datasource.url=jdbc:postgresql://localhost:5432/eventms
spring.datasource.username=your_db_username
spring.datasource.password=your_db_password

# JWT
app.jwt.secret=yourSecretKeyHere
app.jwt.expiration=86400000

# Email
spring.mail.username=your@gmail.com
spring.mail.password=your_app_password
```

**3. Run the application**
```bash
mvn spring-boot:run
```

**4. Test with Postman**

Import the collection or hit endpoints manually. Login first to get a JWT token, then pass it as:
```
Authorization: Bearer <your_token>
```

---

## 🔐 Security Flow

```
POST /api/auth/login
→ Returns JWT token

Every subsequent request:
→ JwtFilter reads Authorization header
→ Validates token using JwtUtil
→ Sets authentication in SecurityContextHolder
→ Request reaches controller only if authenticated
```

---

## 📄 PDF Ticket Sample

On booking, a PDF ticket is automatically generated using **Jasper Reports** and emailed to the user. The ticket includes:

- Event name and venue
- Date and time
- Attendee name
- Booking ID
- Booking status and amount

---

## 🧠 Key Concepts Demonstrated

| Concept | Implementation |
|---|---|
| JWT Security | `JwtFilter` + `JwtUtil` + `SecurityConfig` |
| Global Exception Handling | `@RestControllerAdvice` + custom exceptions |
| DTO Pattern | Separate request/response DTOs with validation |
| Pagination | `PageRequest` + `Page<T>` on all list endpoints |
| N+1 Prevention | `@EntityGraph` on paginated booking queries |
| Async Processing | `@Async` email sending on separate thread |
| Transactional Booking | `@Transactional` on seat decrement + booking save |
| Optimistic Authorization | Owner-only booking cancellation check |
| PDF Generation | Jasper Reports with `JREmptyDataSource` |

---

## 📬 Contact

**Rushabh Jain**
- 📧 rushabhsjain40@gmail.com

---

> Built as a portfolio project to demonstrate Spring Boot REST API development with real-world concepts including security, async processing, and PDF generation.
