# Smart Expense Tracker API

A production-ready RESTful API built with **Java 17+ / 26** and **Spring Boot 3** for managing personal expenses, tracking totals, and analyzing spending by categories. Includes interactive **OpenAPI / Swagger UI** documentation as an optional bonus feature.

---

## 🚀 Features

- **Add an Expense**: Record expenses with `title`, `amount`, `category`, and `date` (with full request validation).
- **View All Expenses**: Retrieve all recorded expenses or filter dynamically by category (`?category=Food`).
- **Category Filtering**: Dedicated endpoint to filter expenses by category path variable or query parameters.
- **Calculate Totals**: Compute overall total spending, total expense count, and category-wise expense breakdown.
- **Delete Expense**: Remove an expense by ID with standard HTTP response status codes.
- **Bonus — Interactive OpenAPI/Swagger UI**: Auto-generated interactive API docs & testing client at `/swagger-ui.html`.

---

## 🛠️ Project Structure

```
.
├── pom.xml                                   # Maven project dependencies & plugins
├── mvnw                                      # Unix/Linux shell Maven wrapper
├── mvnw.cmd                                  # Windows batch Maven wrapper
├── README.md                                 # Project documentation & instructions
├── AI_NOTES.md                               # Notes on AI usage, validations & decisions
├── src/
│   ├── main/
│   │   └── java/com/example/expensetracker/
│   │       ├── ExpenseTrackerApplication.java
│   │       ├── controller/
│   │       │   └── ExpenseController.java
│   │       ├── dto/
│   │       │   ├── ExpenseRequestDTO.java
│   │       │   ├── ExpenseResponseDTO.java
│   │       │   └── ExpenseSummaryResponseDTO.java
│   │       ├── exception/
│   │       │   ├── ExpenseNotFoundException.java
│   │       │   └── GlobalExceptionHandler.java
│   │       ├── model/
│   │       │   └── Expense.java
│   │       ├── repository/
│   │       │   ├── ExpenseRepository.java
│   │       │   └── InMemoryExpenseRepository.java
│   │       └── service/
│   │           └── ExpenseService.java
│   └── test/
│       └── java/com/example/expensetracker/
│           ├── controller/ExpenseControllerTest.java
│           └── service/ExpenseServiceTest.java
```

---

## 📥 Installation

Ensure Java 17 or higher is installed (`java -version`). The repository includes a portable Maven Wrapper (`mvnw` / `mvnw.cmd`), so no separate Maven installation is required.

To install dependencies and compile the application:

```bash
# Windows
.\mvnw.cmd clean compile

# Linux / macOS
./mvnw clean compile
```

---

## ▶️ Running the Server

Start the Spring Boot application server on port `8080`:

```bash
# Windows
.\mvnw.cmd spring-boot:run

# Linux / macOS
./mvnw spring-boot:run
```

Once running:
- **Base API URL**: `http://localhost:8080/api/expenses`
- **Swagger UI (Interactive API Docs)**: `http://localhost:8080/swagger-ui.html`
- **OpenAPI JSON Docs**: `http://localhost:8080/v3/api-docs`

---

## 🧪 Running Tests

Execute the full suite of unit and integration tests:

```bash
# Windows
.\mvnw.cmd test

# Linux / macOS
./mvnw test
```

---

## 📖 API Endpoints Reference

### 1. Add an Expense
- **HTTP Method**: `POST`
- **URL**: `/api/expenses`
- **Request Body**:
  ```json
  {
    "title": "Grocery Shopping",
    "amount": 85.50,
    "category": "Food",
    "date": "2026-07-31"
  }
  ```
- **Response** (`201 Created`):
  ```json
  {
    "id": 1,
    "title": "Grocery Shopping",
    "amount": 85.50,
    "category": "Food",
    "date": "2026-07-31"
  }
  ```

### 2. View All Expenses
- **HTTP Method**: `GET`
- **URL**: `/api/expenses` (Optional query parameter: `?category=Food`)
- **Response** (`200 OK`):
  ```json
  [
    {
      "id": 1,
      "title": "Grocery Shopping",
      "amount": 85.50,
      "category": "Food",
      "date": "2026-07-31"
    }
  ]
  ```

### 3. Filter Expenses by Category
- **HTTP Method**: `GET`
- **URL**: `/api/expenses/category/{category}` (e.g. `/api/expenses/category/Transport`)
- **Response** (`200 OK`): Array of expenses belonging to the specified category.

### 4. Get Total Expenses & Summary Breakdown
- **HTTP Method**: `GET`
- **URL**: `/api/expenses/total` (Optional query parameter: `?category=Food`)
- **Response** (`200 OK`):
  ```json
  {
    "overallTotal": 145.50,
    "totalCount": 2,
    "categoryTotals": {
      "Food": 85.50,
      "Transport": 60.00
    }
  }
  ```

### 5. Delete an Expense
- **HTTP Method**: `DELETE`
- **URL**: `/api/expenses/{id}` (e.g. `/api/expenses/1`)
- **Response**: `204 No Content` (or `404 Not Found` if ID does not exist).

---

## 💡 Example cURL Commands : Using postman we can also perform the http methods directly in the browser 
```bash
# Add Expense
curl -X POST http://localhost:8080/api/expenses \
  -H "Content-Type: application/json" \
  -d '{
  "title":"Coffee & Snacks",
  "amount":12.50,
  "category":"Food",
  "date":"2026-07-31"
  }'

# View All Expenses
curl -X GET http://localhost:8080/api/expenses

# Filter by Category
curl -X GET "http://localhost:8080/api/expenses?category=Food"

# Get Summary & Totals
curl -X GET http://localhost:8080/api/expenses/total

# Delete Expense
curl -X DELETE http://localhost:8080/api/expenses/1

# Update an Expense
curl -X PUT http://localhost:8080/api/expenses/1
-H "Content-Type: application/json"
-d '
{
  "title":"Coffee & Snacks",
  "amount":12.50,
  "category":"Food",
  "date":"2026-07-31"
}

# Patch an Expense
curl -X PATCH http://localhost:8080/api/expenses/1 \
  -H "Content-Type: application/json" \
  -d '{
  "title":"Coffee & Snacks",
  "amount":12.50,
  "category":"Food",
  "date":"2026-07-31"
  }`
```
