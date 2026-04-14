# 🍕 Pizza Store E‑Commerce Backend

A production‑ready REST API backend for a pizza ordering system built with **Spring Boot**, **Spring Security (JWT)**, **Spring Data JPA**, and **MySQL**. Supports customer registration, JWT authentication, menu browsing, order placement with custom toppings, and role‑based admin operations.

---

## ✨ Features

- **User Authentication & Authorisation**
  - JWT (JSON Web Token) based stateless authentication.
  - Role‑based access: `CUSTOMER` and `ADMIN`.
  - Secure password encoding with BCrypt.

- **Pizza Management (Admin)**
  - Add, update, delete pizzas.
  - Mark pizzas as available/unavailable.

- **Topping Management (Admin)**
  - Add new toppings with extra price.

- **Order Placement (Customer)**
  - Create orders with multiple pizzas.
  - Add optional toppings per pizza.
  - Automatic total price calculation (pizza price + toppings × quantity).
  - Order status tracking: `PENDING`, `PAID`, `PREPARING`, `OUT_FOR_DELIVERY`, `DELIVERED`, `CANCELLED`.

- **Customer Features**
  - View available pizzas.
  - View order history.

- **Database Design**
  - Normalized schema with 7 tables.
  - Handles many‑to‑many relationships (order ↔ toppings) via composite keys.

- **API Documentation**
  - Auto‑generated Swagger UI (OpenAPI).

- **Error Handling**
  - Global exception handler with meaningful HTTP status codes.

---

## 🛠️ Tech Stack

| Technology               | Version    |
|--------------------------|------------|
| Java                     | 17+        |
| Spring Boot              | 3.2.5      |
| Spring Security + JWT    | 0.11.5     |
| Spring Data JPA          | 3.2.5      |
| MySQL                    | 8.0+       |
| Maven                    | 3.8+       |
| Lombok                   | (optional) |
| SpringDoc OpenAPI (Swagger) | 2.2.0   |

---

## 🚀 Getting Started

### Prerequisites

- JDK 17 or higher
- MySQL Server (8.0+ recommended)
- Maven (or use the Maven wrapper)
- Postman / cURL (for testing)

### Installation

1. **Clone the repository**
   ```bash
   git clone https://github.com/your-username/pizza-store-backend.git
   cd pizza-store-backend
