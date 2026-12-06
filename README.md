# Product Management System

A full-stack mini project based on the uploaded college specification.

## Technology
- Java 17
- Spring Boot 3.4.5
- Spring Web, Spring Data JPA, Jakarta Validation
- Embedded H2 database (no MySQL setup required)
- HTML5, CSS3, Bootstrap 5 and Vanilla JavaScript

## Features
- Create, read, update and delete products
- Search by product name
- Filter by category and minimum price
- Top-stock report
- Low-stock warnings (quantity below 5)
- Client-side and backend validation
- REST API error responses

## 1. Requirements
Install Java 17 and Maven (or use the Maven support supplied by your IDE). MySQL is not required for this version.

## 2. Database setup
No manual database creation, MySQL installation, username, or password is needed. The application uses an embedded H2 database and creates the required table automatically. Database files are stored in the project's `data` folder.

The optional H2 console is available at `http://localhost:8080/h2-console` after the application starts. Use JDBC URL `jdbc:h2:file:./data/productdb;MODE=MySQL;DB_CLOSE_ON_EXIT=FALSE`, username `sa`, and leave the password blank.

## 4. Run the project
From the project root folder:
```bash
mvn spring-boot:run
```
Or import the folder as an existing Maven project in Eclipse/STS or IntelliJ, wait for dependencies to download, and run `ProductManagementApplication.java`.

## 5. Open the application
Visit: http://localhost:8080/

The frontend is served by Spring Boot. Do not open `index.html` directly from the file system.

## 6. REST API
Base URL: `http://localhost:8080/api/v1/products`

| Method | Endpoint | Purpose |
|---|---|---|
| POST | `/api/v1/products` | Add product |
| GET | `/api/v1/products` | List products |
| GET | `/api/v1/products/{productId}` | Get product |
| PUT | `/api/v1/products/{productId}` | Update product |
| DELETE | `/api/v1/products/{productId}` | Delete product |
| GET | `/api/v1/products/reports/price?minPrice=500` | Minimum price report |
| GET | `/api/v1/products/reports/category?category=Electronics` | Category report |
| GET | `/api/v1/products/reports/top-stock?limit=5` | Top stock report |
| GET | `/api/v1/products/reports/search?keyword=mouse` | Search by name |

## Example JSON for POST
```json
{
  "productName": "Wireless Mouse",
  "category": "Electronics",
  "price": 599.00,
  "quantity": 25
}
```

## Notes
- Hibernate `ddl-auto=update` creates/updates the Products table automatically.
- This ZIP uses H2 to avoid the MySQL `Communications link failure` / `Connection refused` error. Your data is stored locally in `data/productdb`.
- Bootstrap is loaded from its public CDN, so the browser needs an internet connection for Bootstrap styling.
- The low-stock threshold in the demo UI is quantity below 5.
- If MySQL uses a different port, update the JDBC URL in `application.properties`.

<img width="1158" height="902" alt="Screenshot 2026-12-01 094704" src="https://github.com/user-attachments/assets/9ad95a01-e425-4969-b881-3b72b4725d3a" />

<img width="1157" height="916" alt="Screenshot 2026-12-01 095209" src="https://github.com/user-attachments/assets/2285d337-2aea-4050-9a94-6b0fbce3c350" />

<img width="1186" height="913" alt="Screenshot 2026-12-01 095237" src="https://github.com/user-attachments/assets/10bdfd28-0f1b-4ae3-bd60-6a015b6323be" />



