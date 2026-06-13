# Payment Management REST API

A Spring Boot REST API for managing payment transactions, built with layered architecture (Controller-Service-Repository), Spring Data JPA, and an H2 in-memory database.

## Features
- Full CRUD operations for payment records
- Enum-based Payment Status (`PENDING`, `SUCCESS`, `FAILED`, `REFUNDED`, `CANCELLED`) and Payment Mode (`CREDIT_CARD`, `DEBIT_CARD`, `NET_BANKING`, `UPI`, `WALLET`, `CASH`)
- Generic `ApiResponse<T>` wrapper for consistent success/error responses
- Request validation using `jakarta.validation` (Bean Validation)
- Global exception handling (`@RestControllerAdvice`) for clean error responses
- Filter payments by status, payment mode, or payer name
- Partial update endpoint to change payment status
- H2 in-memory database with console enabled for quick inspection

## Tech Stack
- Java 17
- Spring Boot 3.2.5
- Spring Data JPA / Hibernate
- H2 Database
- Maven
- Bean Validation (Hibernate Validator)

## Project Structure
```
src/main/java/com/satya/paymentapi
├── controller     # REST endpoints
├── service        # Business logic
├── repository     # JPA repositories
├── model          # JPA entities
├── dto            # Request DTOs and ApiResponse wrapper
├── enums          # PaymentStatus, PaymentMode
└── exception       # Custom exceptions & global handler
```

## Getting Started

### Prerequisites
- Java 17+
- Maven 3.6+

### Run the application
```bash
mvn spring-boot:run
```

The application starts on `http://localhost:8080`

### H2 Console
Available at `http://localhost:8080/h2-console`
- JDBC URL: `jdbc:h2:mem:paymentdb`
- Username: `sa`
- Password: (leave blank)

## API Endpoints

| Method | Endpoint | Description |
|--------|----------|-------------|
| POST   | `/api/v1/payments` | Create a new payment |
| GET    | `/api/v1/payments` | Get all payments |
| GET    | `/api/v1/payments/{id}` | Get payment by ID |
| PUT    | `/api/v1/payments/{id}` | Update a payment |
| DELETE | `/api/v1/payments/{id}` | Delete a payment |
| GET    | `/api/v1/payments/status/{status}` | Filter payments by status |
| GET    | `/api/v1/payments/mode/{mode}` | Filter payments by payment mode |
| GET    | `/api/v1/payments/search?payerName=John` | Search payments by payer name |
| PATCH  | `/api/v1/payments/{id}/status?status=SUCCESS` | Update payment status only |

## Sample Request

**POST** `/api/v1/payments`
```json
{
  "payerName": "John Doe",
  "payeeName": "Jane Smith",
  "amount": 1500.50,
  "paymentMode": "UPI",
  "referenceNumber": "TXN123456"
}
```

**Sample Response**
```json
{
  "success": true,
  "message": "Payment created successfully",
  "data": {
    "id": 1,
    "payerName": "John Doe",
    "payeeName": "Jane Smith",
    "amount": 1500.50,
    "paymentMode": "UPI",
    "status": "PENDING",
    "referenceNumber": "TXN123456",
    "createdAt": "2026-06-13T10:00:00",
    "updatedAt": "2026-06-13T10:00:00"
  },
  "timestamp": "2026-06-13T10:00:00"
}
```

## Author
**Satya Prakash Kushwaha**
Java Backend Developer | Spring Boot | Microservices | REST APIs
