# Expense Tracker API

A RESTful Expense Tracker API built using Spring Boot, Spring Data JPA, Hibernate, and PostgreSQL. The application allows users to manage expenses, categorize spending, generate reports, and analyze monthly expenses.

---

## Features

### Expense Management
- Create Expense
- Get All Expenses
- Get Expense By ID
- Update Expense
- Delete Expense

### Reporting
- Monthly Expense Report
- Category Wise Expense Report

### Validation
- Input Validation using Bean Validation
- Custom Error Messages

### Exception Handling
- Global Exception Handling
- Resource Not Found Handling

### Database
- PostgreSQL Integration
- Hibernate ORM
- JPA Repository

---

## Tech Stack

### Backend
- Java 17
- Spring Boot 3
- Spring Data JPA
- Hibernate

### Database
- PostgreSQL

### Utilities
- Lombok
- Bean Validation

### Build Tool
- Maven

---

## Project Structure

```text
src/main/java/com/expensetracker
│
├── controller
│   ├── ExpenseController.java
│   └── ReportController.java
│
├── dto
│   ├── ExpenseRequest.java
│   ├── ExpenseResponse.java
│   └── MonthlyReportResponse.java
│
├── entity
│   ├── Expense.java
│   └── Category.java
│
├── repository
│   └── ExpenseRepository.java
│
├── service
│   └── ExpenseService.java
│
├── exception
│   ├── ResourceNotFoundException.java
│   └── GlobalExceptionHandler.java
│
└── ExpenseTrackerApplication.java
```

---

## Database Schema

### expenses

| Column | Type |
|----------|----------|
| id | BIGINT |
| title | VARCHAR |
| amount | NUMERIC(38,2) |
| category | VARCHAR |
| expense_date | DATE |
| created_at | TIMESTAMP |

---

## Categories

```java
FOOD
TRANSPORT
SHOPPING
ENTERTAINMENT
HEALTH
OTHER
```

---

## API Endpoints

### Create Expense

```http
POST /api/expenses
```

Request

```json
{
  "title": "Pizza",
  "amount": 500,
  "category": "FOOD",
  "expenseDate": "2026-06-20"
}
```

Response

```json
{
  "id": 1,
  "title": "Pizza",
  "amount": 500.00,
  "category": "FOOD",
  "expenseDate": "2026-06-20"
}
```

---

### Get All Expenses

```http
GET /api/expenses
```

---

### Get Expense By ID

```http
GET /api/expenses/{id}
```

Example

```http
GET /api/expenses/1
```

---

### Update Expense

```http
PUT /api/expenses/{id}
```

Request

```json
{
  "title": "Burger",
  "amount": 700,
  "category": "FOOD",
  "expenseDate": "2026-06-20"
}
```

---

### Delete Expense

```http
DELETE /api/expenses/{id}
```

Response

```text
Expense Deleted Successfully
```

---

## Reports

### Monthly Expense Report

```http
GET /api/reports/monthly
```

Response

```json
{
  "totalAmount": 6150.00
}
```

---

### Category Wise Expense Report

```http
GET /api/reports/category
```

Response

```json
{
  "TRANSPORT": 550.00,
  "ENTERTAINMENT": 300.00,
  "SHOPPING": 2500.00,
  "HEALTH": 1600.00,
  "FOOD": 1200.00
}
```

---

## Validation

### ExpenseRequest

```java
@NotBlank
private String title;

@NotNull
@DecimalMin("0.01")
private BigDecimal amount;

@NotNull
private Category category;

@NotNull
private LocalDate expenseDate;
```

Example Invalid Request

```json
{
  "title": "",
  "amount": 0,
  "category": "FOOD",
  "expenseDate": "2026-06-20"
}
```

---

## PostgreSQL Configuration

Create Database

```sql
CREATE DATABASE expense_tracker;
```

Configure Application

```properties
spring.datasource.url=jdbc:postgresql://localhost:5432/expense_tracker
spring.datasource.username=postgres
spring.datasource.password=your_password

spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true

server.port=8080
```

---

## Running the Application

### Build

Windows

```powershell
.\mvnw.cmd clean install
```

Linux / Mac

```bash
./mvnw clean install
```

---

### Run

Windows

```powershell
.\mvnw.cmd spring-boot:run
```

Linux / Mac

```bash
./mvnw spring-boot:run
```

---

## Sample SQL Data

```sql
INSERT INTO expenses
(title, amount, category, expense_date, created_at)
VALUES
('Pizza', 500.00, 'FOOD', '2026-06-20', NOW()),
('Bus Ticket', 100.00, 'TRANSPORT', '2026-06-20', NOW()),
('Movie', 300.00, 'ENTERTAINMENT', '2026-06-21', NOW()),
('Medicine', 400.00, 'HEALTH', '2026-06-22', NOW()),
('Burger', 700.00, 'FOOD', '2026-06-25', NOW()),
('Shopping Mall', 2500.00, 'SHOPPING', '2026-06-26', NOW()),
('Doctor Visit', 1200.00, 'HEALTH', '2026-06-27', NOW()),
('Train Ticket', 450.00, 'TRANSPORT', '2026-06-28', NOW());
```

---

## Screenshots

Suggested screenshots:

```text
01-create-expense.png
02-get-all-expenses.png
03-get-expense-by-id.png
04-validation-error.png
05-update-expense.png
06-verify-update.png
07-monthly-report.png
08-category-report.png
09-expenses-table.png
10-sql-monthly-report.png
11-sql-category-report.png
```

---

## Skills Demonstrated

- Spring Boot REST APIs
- Spring Data JPA
- Hibernate ORM
- PostgreSQL
- DTO Pattern
- Validation
- CRUD Operations
- Repository Pattern
- Service Layer Architecture
- Exception Handling
- Aggregate Queries
- Reporting APIs
- Maven

---

## What I Learned

- DTO Design Pattern
- Request and Response Mapping
- Bean Validation
- Exception Handling
- JPA Repository Queries
- Aggregate Functions (SUM)
- Reporting APIs
- PostgreSQL Integration
- Spring Boot Architecture

---

## Author

**Aman**

Java Backend Developer

Spring Boot | PostgreSQL | Hibernate | REST APIs