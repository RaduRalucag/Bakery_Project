# 🥐 BakeryProject

---

## 📌 Overview

**BakeryProject** is a backend application developed with **Spring Boot** that provides a REST API for managing a network of bakeries and their core operations: products, employees, customers, and orders.

The application follows a layered architecture that ensures clean separation of concerns, maintainability, and scalability.

---

## 🏗️ Architecture

The application is structured into the following layers:

- **Controller Layer** - exposes REST endpoints
- **Service Layer** - contains business logic
- **Persistence Layer** - JPA entities and repositories
- **DTO Layer** - request objects and validation

---

# ⭐ Main Features

---

## 1️⃣ Bakery Management

Manages bakeries within the system.

### Features:
- create bakery
- list bakeries
- update bakery
- delete bakery

---

## 2️⃣ Product Catalog per Bakery

Manages products, each product being associated with a specific bakery.

### Features:
- create product for a bakery
- list products
- filter products by bakery
- update product
- delete product

---

## 3️⃣ Employee Management per Bakery

Manages employees, each employee being associated with a bakery.

### Features:
- create employee for a bakery
- list employees
- filter employees by bakery
- update employee
- delete employee

---

## 4️⃣ Customer Management

Manages customers who can place orders.

### Features:
- create customer
- list customers
- update customer
- delete customer

---

## 5️⃣ Order Placement

Handles order creation and management.

### Features:
- place order
- list orders
- view order by ID
- delete order

---

# 📋 Business Requirements (10)

---

1. **BR1** - The system must support full CRUD operations for bakeries.
2. **BR2** - Each product must be associated with an existing bakery.
3. **BR3** - Product creation requires a valid `bakeryId`.
4. **BR4** - The system must allow filtering products by bakery.
5. **BR5** - Each employee must be associated with an existing bakery.
6. **BR6** - Employee creation requires a valid `bakeryId`.
7. **BR7** - The system must allow filtering employees by bakery.
8. **BR8** - The system must support full CRUD operations for customers.
9. **BR9** - Order placement requires valid `customerId`, `employeeId`, and `productId` references.
10. **BR10** - An order must contain at least one product with a positive quantity.

---

# ⚙️ Application Functionalities

---

## 🏠 Bakery

- Create bakery  
- Get all bakeries  
- Get bakery by ID  
- Update bakery  
- Delete bakery  

---

## 🍞 Product

- Create product (with `bakeryId`)
- Get all products
- Get product by ID
- Get products by bakery
- Update product
- Delete product

---

## 👨‍🍳 Employee

- Create employee (with `bakeryId`)
- Get all employees
- Get employee by ID
- Get employees by bakery
- Update employee
- Delete employee

---

## 👤 Customer

- Create customer
- Get all customers
- Get customer by ID
- Update customer
- Delete customer

---

## 🧾 Order

- Place order
- Get all orders
- Get order by ID
- Delete order

---

# 🔗 API Endpoints

---

## Bakery
- POST /bakeries
- GET /bakeries
- GET /bakeries/{id}
- PUT /bakeries/{id}
- DELETE /bakeries/{id}

## Product
- POST /products
- GET /products
- GET /products/{id}
- GET /products/by-bakery/{bakeryId}
- PUT /products/{id}
- DELETE /products/{id}

## Employee
- POST /employees
- GET /employees
- GET /employees/{id}
- GET /employees/by-bakery/{bakeryId}
- PUT /employees/{id}
- DELETE /employees/{id}

## Customer
- POST /customers
- GET /customers
- GET /customers/{id}
- PUT /customers/{id}
- DELETE /customers/{id}

## Order
- POST /orders
- GET /orders
- GET /orders/{id}
- DELETE /orders/{id}

---


# 🧪 Testing

---

The project includes:
- **Controller tests** using MockMvc
- **Service tests** using JUnit and Mockito
- Automatic request validation using `@Valid`

