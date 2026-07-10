# Inventory Management System

A RESTful Inventory Management System built with **Spring Boot** and **PostgreSQL**. It allows you to manage products, categories, suppliers, and track stock movements (purchases, sales, returns, damages, and manual adjustments) with a fully documented API via Swagger/OpenAPI.

## Features

- **Category Management** — Create, view, update, and delete product categories.
- **Supplier Management** — Manage supplier details including name, email, phone, and address.
- **Product Management** — 
  - Create products linked to a category and supplier
  - Fetch by product code
  - Paginated listing with sorting
  - Keyword search by product name or category.
  - Soft Delete(Discontinue Product)
- **Stock Movement Tracking** — Record and view a full history of stock changes per product:
  - Purchase
  - Sale
  - Return
  - Damage
  - Manual adjustment (increase / decrease)
- **DTO-based request/response architecture with mapper classes**
- **Validation & Error Handling** — Request validation (`jakarta.validation`) with a global exception handler for clean, consistent error responses.
- **API Documentation** — Interactive Swagger UI powered by `springdoc-openapi`.

## Tech Stack

| Layer          | Technology                     |
|----------------|---------------------------------|
| Language       | Java 25                        |
| Framework      | Spring Boot 4.1.0               |
| Data Access    | Spring Data JPA / Hibernate     |
| Database       | PostgreSQL                      |
| Validation     | Spring Boot Starter Validation  |
| API Docs       | springdoc-openapi-starter-webmvc-ui |
| Boilerplate    | Lombok                          |
| Build Tool     | Maven                           |

## Project Structure

```
inventoryManagement/
├── src/main/java/com/akshay/inventoryManagement/
│   ├── controller/     # REST controllers (Category, Supplier, Product, StockMovement)
│   ├── service/        # Business logic
│   ├── repo/           # Spring Data JPA repositories
│   ├── entity/         # JPA entities (Product, Category, Supplier, StockMovement)
│   ├── dto/
│   │   ├── request/    # Request payloads
│   │   └── response/   # Response payloads
│   ├── mapper/         # Entity <-> DTO mappers
│   ├── enums/           # ProductStatus, MovementType
│   └── exceptions/      # Custom exceptions + Global exception handler
└── src/main/resources/
    └── application.properties
```

## Prerequisites

- Java 25 (JDK)
- Maven (or use the included `mvnw` / `mvnw.cmd` wrapper)
- PostgreSQL running locally (or accessible remotely)

## Getting Started

### 1. Clone the repository

```bash
git clone <your-repo-url>
cd inventoryManagement
```

### 2. Create the database

Create a PostgreSQL database named `Inventory` (or update the name in `application.properties` to match your own):

```sql
CREATE DATABASE "Inventory";
```

### 3. Configure the database connection

Open `src/main/resources/application.properties` and update the values below with your own PostgreSQL credentials:

```properties
spring.datasource.url=jdbc:postgresql://localhost:5432/Inventory
spring.datasource.username=your_username
spring.datasource.password=your_password
```

> ⚠️ **Important:** Replace `your_username` and `your_password` in `application.properties` with your actual database username and password before running the application. Do not commit real credentials to a public repository — consider using environment variables or a `.gitignore`d local properties file for production use.

### 4. Build the project

```bash
./mvnw clean install
```

### 5. Run the application

```bash
./mvnw spring-boot:run
```

The application will start on `http://localhost:8080` by default.

## API Documentation

Once the application is running, the interactive Swagger UI is available at:

```
http://localhost:8080/swagger-ui/index.html
```

## Screenshots

### Swagger UI

Interactive API documentation showing all available endpoints.

![Swagger UI](images/swagger-ui.png)

---

### Products Table (PostgreSQL)

The `products` table storing product information, pricing, quantity, category, supplier, and status.

![Products Table](images/products-table.png)

---

### Stock Movements Table

The `stock_movements` table maintaining a complete audit trail of purchases, sales, returns, damages, and stock adjustments.

![Stock Movements Table](images/stock-movements-table.png)

---

## API Overview

### Categories — `/categories`
| Method | Endpoint              | Description             |
|--------|------------------------|--------------------------|
| POST   | `/categories`          | Create a new category   |
| GET    | `/categories`          | Get all categories      |
| GET    | `/categories/{id}`     | Get category by ID      |
| PUT    | `/categories/{id}`     | Update a category       |
| DELETE | `/categories/{id}`     | Delete a category       |

### Suppliers — `/suppliers`
| Method | Endpoint              | Description             |
|--------|------------------------|--------------------------|
| POST   | `/suppliers`           | Create a new supplier   |
| GET    | `/suppliers`           | Get all suppliers       |
| GET    | `/suppliers/{id}`      | Get supplier by ID      |
| PUT    | `/suppliers/{id}`      | Update a supplier       |
| DELETE | `/suppliers/{id}`      | Delete a supplier       |

### Products — `/products`
| Method | Endpoint                          | Description                                   |
|--------|------------------------------------|------------------------------------------------|
| POST   | `/products`                       | Create a new product                          |
| GET    | `/products/{productCode}`         | Get a product by product code                 |
| GET    | `/products`                       | Get all products (paginated, sortable)        |
| GET    | `/products/search?keyword=`       | Search products by name or category keyword   |
| PUT    | `/products/{productCode}`         | Update a product                              |
| DELETE | `/products/{productCode}`         | Discontinue a product                         |

### Stock Movements — `/products/{productCode}`
| Method | Endpoint                                   | Description                          |
|--------|----------------------------------------------|---------------------------------------|
| GET    | `/products/{productCode}/movements`         | View stock movement history          |
| POST   | `/products/{productCode}/purchase`          | Add stock via purchase               |
| POST   | `/products/{productCode}/sale`              | Reduce stock via sale                |
| POST   | `/products/{productCode}/return`            | Add stock via return                 |
| POST   | `/products/{productCode}/damage`            | Reduce stock due to damage           |
| POST   | `/products/{productCode}/adjustment/increase` | Manually increase stock            |
| POST   | `/products/{productCode}/adjustment/decrease` | Manually decrease stock            |

## Sample Request Bodies

**Create Category**
```json
{
  "name": "Electronics",
  "description": "Electronic gadgets and accessories"
}
```

**Create Supplier**
```json
{
  "name": "Tech Distributors Pvt Ltd",
  "email": "contact@techdist.com",
  "phone": "9876543210",
  "address": "123 Industrial Area, Hyderabad"
}
```

**Create Product**
```json
{
  "productCode": "PRD-001",
  "name": "Wireless Mouse",
  "description": "Ergonomic wireless mouse",
  "price": 799.00,
  "quantity": 50,
  "categoryId": 1,
  "supplierId": 1
}
```

## Error Handling

The application uses a centralized `GlobalExceptionHandler` to return meaningful HTTP responses for cases such as:
- Product / Category / Supplier not found
- Duplicate product code, category name, email, or phone
- Insufficient stock for a sale
- Invalid quantity or sort/direction parameters

## Future Enhancements

- JWT Authentication & Authorization
- Unit Testing (JUnit & Mockito)
- Docker Support
- Deployment

## License

This project is intended for learning and educational purposes.
