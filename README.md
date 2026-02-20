# E-Commerce Backend

A RESTful e-commerce backend API built with Spring Boot, featuring JWT authentication, Razorpay payment integration, and a complete shopping workflow.

## Tech Stack

- **Java 17** with **Spring Boot 3.2.2**
- **Spring Security** with JWT authentication
- **Spring Data JPA** with **MySQL**
- **Razorpay** payment gateway
- **Lombok** for boilerplate reduction
- **Maven** for build management

## Features

- User registration & login with JWT token-based auth
- Product catalog with advanced filtering, search, and pagination
- Hierarchical categories (3 levels)
- Shopping cart management
- Order lifecycle (Placed → Confirmed → Shipped → Delivered / Cancelled)
- Product ratings and reviews
- Razorpay payment link generation and verification
- Admin endpoints for product and order management

## Project Structure

```
src/main/java/com/shlok/ecommercebackendproject/
├── controller/       # REST controllers
├── model/            # JPA entities
├── repository/       # Spring Data JPA repositories
├── service/          # Service interfaces & implementations
├── request/          # Request DTOs
├── response/         # Response DTOs
├── exception/        # Custom exceptions
└── security/         # JWT & Spring Security config
```

## Getting Started

### Prerequisites

- Java 17+
- Maven
- MySQL

### Setup

1. Clone the repository:
   ```bash
   git clone https://github.com/your-username/ecommerce-backend-project.git
   cd ecommerce-backend-project
   ```

2. Create a MySQL database:
   ```sql
   CREATE DATABASE my_ecommerce_backend;
   ```

3. Update `src/main/resources/application.properties` with your database credentials:
   ```properties
   spring.datasource.url=jdbc:mysql://127.0.0.1:3306/my_ecommerce_backend
   spring.datasource.username=root
   spring.datasource.password=YOUR_PASSWORD
   ```

4. Configure Razorpay API keys in `application.properties`:
   ```properties
   razorpay.api.key=YOUR_RAZORPAY_KEY
   razorpay.api.secret=YOUR_RAZORPAY_SECRET
   ```

5. Run the application:
   ```bash
   mvn spring-boot:run
   ```

The server starts at `http://localhost:5454`.

## API Endpoints

### Authentication (Public)

| Method | Endpoint        | Description       |
|--------|-----------------|-------------------|
| POST   | `/auth/signup`  | Register new user |
| POST   | `/auth/login`   | Login & get JWT   |

### Products (Public)

| Method | Endpoint                    | Description                          |
|--------|-----------------------------|--------------------------------------|
| GET    | `/api/products`             | Filter products (category, color, size, price, sort, pagination) |
| GET    | `/api/products/id/{id}`     | Get product by ID                    |
| GET    | `/api/products/search`      | Search products by query             |

### Cart (Authenticated)

| Method | Endpoint                        | Description            |
|--------|---------------------------------|------------------------|
| GET    | `/api/cart/`                    | Get user's cart        |
| PUT    | `/api/cart/add`                 | Add item to cart       |
| PUT    | `/api/cart_items/{cartItemId}`  | Update cart item       |
| DELETE | `/api/cart_items/{cartItemId}`  | Remove item from cart  |

### Orders (Authenticated)

| Method | Endpoint               | Description          |
|--------|------------------------|----------------------|
| POST   | `/api/orders/`         | Create order         |
| GET    | `/api/orders/user`     | Get order history    |
| GET    | `/api/orders/{id}`     | Get order by ID      |

### Payments (Authenticated)

| Method | Endpoint                  | Description                    |
|--------|---------------------------|--------------------------------|
| POST   | `/api/payments/{orderId}` | Create Razorpay payment link   |
| GET    | `/api/payments`           | Verify payment callback        |

### Ratings & Reviews (Authenticated)

| Method | Endpoint                          | Description               |
|--------|-----------------------------------|---------------------------|
| POST   | `/api/ratings/create`             | Rate a product            |
| GET    | `/api/ratings/product/{id}`       | Get product ratings       |
| POST   | `/api/reviews/create`             | Review a product          |
| GET    | `/api/reviews/product/{id}`       | Get product reviews       |

### User (Authenticated)

| Method | Endpoint             | Description        |
|--------|----------------------|--------------------|
| GET    | `/api/users/profile` | Get user profile   |

### Admin - Products

| Method | Endpoint                                  | Description            |
|--------|-------------------------------------------|------------------------|
| POST   | `/api/admin/products/`                    | Create product         |
| POST   | `/api/admin/products/creates`             | Batch create products  |
| PUT    | `/api/admin/products/{id}/update`         | Update product         |
| DELETE | `/api/admin/products/{id}/delete`         | Delete product         |
| GET    | `/api/admin/products/all`                 | Get all products       |

### Admin - Orders

| Method | Endpoint                                  | Description            |
|--------|-------------------------------------------|------------------------|
| GET    | `/api/admin/orders/`                      | Get all orders         |
| PUT    | `/api/admin/orders/{id}/confirmed`        | Confirm order          |
| PUT    | `/api/admin/orders/{id}/ship`             | Ship order             |
| PUT    | `/api/admin/orders/{id}/deliver`          | Deliver order          |
| PUT    | `/api/admin/orders/{id}/cancel`           | Cancel order           |
| DELETE | `/api/admin/orders/{id}/delete`           | Delete order           |

## Authentication

All `/api/**` endpoints require a JWT token in the `Authorization` header:

```
Authorization: Bearer <token>
```

Obtain a token by signing up or logging in through the `/auth` endpoints.

## Data Models

- **User** — name, email, password, role, addresses, payment info
- **Product** — title, description, price, discount, brand, color, sizes, category, ratings/reviews
- **Category** — hierarchical (top → second → third level)
- **Cart / CartItem** — per-user cart with product items and quantities
- **Order / OrderItem** — order with status tracking and payment details
- **Rating** — numeric product rating (per user)
- **Review** — text product review (per user)
- **Address** — user shipping addresses