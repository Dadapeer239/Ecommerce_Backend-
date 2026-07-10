# E-Commerce Backend (Spring Boot)

A REST API backend for a small e-commerce application, built with Java, Spring Boot, and MySQL.

## Features
- View all products / single product
- Add items to cart
- Place orders

## Tech Stack
- Java 17
- Spring Boot 3
- Spring Data JPA
- MySQL

## API Endpoints
| Method | Endpoint | Description |
|--------|----------|--------------|
| GET | /api/products | Get all products |
| GET | /api/products/{id} | Get product by ID |
| POST | /api/cart | Add item to cart |
| GET | /api/cart | Get all cart items |
| POST | /api/orders | Place an order |

## How to Run
1. Create the MySQL database using the SQL script in `/database`
2. Update `application.properties` with your DB credentials
3. Run `EcommerceBackendApplication.java`
4. Backend runs on `http://localhost:8080`
