# 📦 IntelStock API

API REST construída com **Spring Boot 3 + SQLite + JPA** para o sistema de gestão IntelStock.

Este repositório contém a camada REST do IntelStock, expondo a funcionalidade do backend via HTTP/JSON. Ele compartilha o mesmo banco SQLite (`store.db`) usado pela versão CLI, permitindo que ambas as interfaces operem sobre os mesmos dados.

---

## 🚀 Sobre a API

A API expõe a lógica de gestão de estoque como endpoints RESTful, permitindo que um futuro frontend (React, HTML, etc.) interaja com o IntelStock via HTTP em vez do terminal.

### Endpoints Atuais

| Método | Endpoint                | Descrição                              |
|--------|-------------------------|----------------------------------------|
| GET    | `/api/products`         | Lista todos os produtos ativos         |
| GET    | `/api/products/{id}`    | Busca um produto pelo ID               |
| POST   | `/api/products`         | Cria um novo produto                   |
| PUT    | `/api/products/{id}`    | Atualiza um produto existente          |
| DELETE | `/api/products/{id}`    | Faz soft delete de um produto          |
| GET    | `/api/products/ping`    | Health check                           |

---

## 🛠️ Tecnologias Utilizadas

*   **Java 17**
*   **Spring Boot 3.3.5**
*   **Spring Data JPA / Hibernate**
*   **SQLite** (via `xerial/sqlite-jdbc`)
*   **Maven**

---

## ⚙️ Como Executar

1. Certifique-se de que o banco SQLite existe em `~/system-intelstock/store.db`.
2. Inicie a API:
   ```bash
   ./mvnw spring-boot:run

<details>
<summary><b>🇺🇸 Click here to read in English</b></summary>
<br>


# 📦 IntelStock API

REST API built with **Spring Boot 3 + SQLite + JPA** for the IntelStock management system.

This repository contains the REST layer of IntelStock, exposing the backend functionality via HTTP/JSON. It shares the same SQLite database (`store.db`) used by the CLI version, allowing both interfaces to operate on the same data.

---

## 🚀 About the API

The API exposes the inventory management logic as RESTful endpoints, enabling a future frontend (React, HTML, etc.) to interact with IntelStock over HTTP instead of the terminal.

### Current Endpoints

| Method | Endpoint                | Description                           |
|--------|-------------------------|---------------------------------------|
| GET    | `/api/products`         | List all active products              |
| GET    | `/api/products/{id}`    | Get a product by ID                   |
| POST   | `/api/products`         | Create a new product                  |
| PUT    | `/api/products/{id}`    | Update an existing product            |
| DELETE | `/api/products/{id}`    | Soft delete a product                 |
| GET    | `/api/products/ping`    | Health check                          |

---

## 🛠️ Technologies Used

*   **Java 17**
*   **Spring Boot 3.3.5**
*   **Spring Data JPA / Hibernate**
*   **SQLite** (via `xerial/sqlite-jdbc`)
*   **Maven**

---

## ⚙️ How to Run

1. Make sure the SQLite database exists at `~/system-intelstock/store.db`.
2. Start the API:
   ```bash
   ./mvnw spring-boot:run



</details>







