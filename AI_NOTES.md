# AI Notes & Collaboration Reflection

**Smart Expense Tracker REST API**.

This project is done by me and with the help of AI(Antigravity AI) and this process involves Designing of the project and Backend Development and Testing.
---

##  1. AI-Generated vs. Human-Authored Code Breakdown

### AI-Generated Parts:
-1. **Boilerplate DTO & Entity Definitions**: Initial creation of Java model classes (`Expense.java`), Data Transfer Objects (`ExpenseRequestDTO.java`, `ExpenseResponseDTO.java`, `ExpenseSummaryResponseDTO.java`), including standard getters, setters, constructors, `equals()`, `hashCode()`, and `toString()`.

-2. **Springdoc OpenAPI / Swagger Annotations**: Annotation boilerplates like `@Tag`, `@Operation`, `@ApiResponse`, and `@Schema` on controller endpoints and DTO fields.

-3. **Maven Configuration (`pom.xml`)**: Standard Spring Boot 3 starter dependencies (`spring-boot-starter-web`, `spring-boot-starter-validation`, `springdoc-openapi-starter-webmvc-ui`, `spring-boot-starter-test`).

-4. **Initial Test Templates**: Test structure templates for unit tests (`ExpenseServiceTest`) and Spring `MockMvc` integration tests (`ExpenseControllerTest`).

-5. **Swagger Configuration**: Swagger annotations and configuration for the API documentation.

-6. **Types of HTTP status codes**: 
1. 200 OK
2. 201 Created
3. 202 Accepted
4. 204 No Content
5. 400 Bad Request
6. 401 Unauthorized
7. 403 Forbidden
8. 404 Not Found
9. 405 Method Not Allowed
10. 500 Internal Server Error
11. 501 Not Implemented
12. 502 Bad Gateway
13. 504 Gateway Timeout
These are the most common used http codes that are used in this project to check the status of the project and also the responses of the API endpoints.


### Human-Authored & Designed Parts:
-1. **Architectural & Layered Design**: Designing the strict separation of concerns into Controller -> Service -> Repository layers, using interface-driven repository abstraction (`ExpenseRepository` -> `InMemoryExpenseRepository`).

-2. **Data Validation & Business Rules**: Defining validation rules (`@NotBlank`, `@NotNull`, `@Positive`), selecting `BigDecimal` over `double`/`float` to eliminate currency rounding errors, and designing category summary aggregation maps (`Map<String, BigDecimal>`).

-3. **Global Error Handling Architecture**: Crafting `GlobalExceptionHandler` with standardized JSON error payloads (`timestamp`, `status`, `error`, `message`, `details`) instead of returning raw Spring default exception stack traces.

-4. **Thread Safety Strategy**: Choosing `ConcurrentHashMap` and `AtomicLong` for atomic ID generation in the repository implementation to handle concurrent API requests safely without race conditions.

-5. **Database Connection**: We can also connect to the database for storing the data but in this project i didnt connect to the database because the user didnt ask to connect to the database for storing the data. 
**Types of DataBase**
1.MySQL
2.PostgreSQL
3.MongoDB
4.Oracle
5.SQL Server

I have given a sample connection in the `Application properties` file. 
**Database Connection Example**:
`spring.datasource.url=jdbc:mysql://localhost:3306/Database_name`
`spring.datasource.username=root`
`spring.datasource.password=user_password`
`spring.datasource.driver-class-name=com.mysql.cj.jdbc.Driver`

-6. **Custome Exception Handling**: Due to insufficient Exception Handling it is not enhalf to perform the big projects so i have developed the custom exception handling to manage the various exception using user defined exception extended with Exceptions **such as ExpenseNotFoundException, InvalidExpenseDataException etc** and also included the **GlobalExceptionHandler** to handle the exceptions in a user friendly manner.

-7. **Postman Configuaration**: I have tested using postman to check the API endpoints and responses and also to confirm if the API endpoints are working as expected. And also to confirm the HTTP and also the methods like
1.GET
2.POST
3.PUT
4.DELETE
5.PATCH
These are the various HTTP methods used in the project. It is used to perform the operations on the data.

**Suggesstions to not to use Ai**: 
      Now a days its a common thing to use ai by using ai it is very easy to develop the projects but there are some disadvatanges too. 

1. **By using of Ai we can develop the projects very easily but we are not able to understand the code properly without knowing what really happens inside of the backend and end points**

2. **Ai is not able to understand the logic properly. so when we are developing a project we should have a proper understanding of the project and the logic behind it and aslo dont depend upon ai on logics beacuse business is the main thing of the project ai makes mistakes some times it we leave it without checking and analysing may leads to the project crash and errors.**

3. **Security issues - using of ai may leads to the security issues because ai may not understand the logic properly and may not provide the secure code and also it may provide the outdated code and also the code may not be optimized and it cant think like a humans. it cant handle the edge cases properly so always double check the code generated by ai.**

4. **Always test the code generated by ai. beacuse it may not work as expected. and also it may not handle the edge cases properly.**

5. **Always double check the code generated by ai. beacuse it may not work as expected. and also it may not handle the edge cases properly.**

**So last and final thing use AI for learing purposes but dont use it for developing projects. and also use it for getting ideas but dont use it for getting the logic.**

---

## 2. Validations, Modifications, and Testing of AI Output

- **Validation of Financial Types (`BigDecimal`)**:
  - *Observation*: AI initially suggested using `Double` or `float` for expense amounts.
  - *Action & Rationale*: Changed `amount` field type to `java.math.BigDecimal` across all DTOs, domain models, and service calculation routines. Floating-point types introduce binary rounding errors (e.g. `0.1 + 0.2 = 0.30000000000000004`), which is unacceptable for financial tracking.
- **Case-Insensitive Category Filtering**:
  - *Observation*: AI generated standard string equality `.equals(category)` for filtering.
  - *Action & Rationale*: Updated the category filtering logic in `InMemoryExpenseRepository` and `ExpenseService` to use `.equalsIgnoreCase(category.trim())`. This improves user experience when users search for `"food"`, `"FOOD"`, or `"Food"`.
- **HTTP Status Code Corrections**:
  - *Observation*: The initial controller template returned HTTP `200 OK` for creation endpoints and HTTP `200 OK` for deletion.
  - *Action & Rationale*: Explicitly changed `POST /api/expenses` to return `HTTP 201 Created` with a `Location`/body payload, and `DELETE /api/expenses/{id}` to return `HTTP 204 No Content`, conforming strictly to RESTful best practices.
- **Bean Validation Handling**:
  - *Observation*: AI output didn't catch `HttpMessageNotReadableException` when invalid JSON strings were sent for numbers or dates.
  - *Action & Rationale*: Added an explicit `@ExceptionHandler(HttpMessageNotReadableException.class)` in `GlobalExceptionHandler` to return user-friendly `400 Bad Request` messages instead of internal server errors (`500`).

---

## 3. Rejected AI Suggestions & Rationale

1. **Rejected: Full Spring Data JPA / H2 Database Setup**:
   - *AI Suggestion*: Use `spring-boot-starter-data-jpa` with an embedded H2 database or SQLite.
   - *Rationale for Rejection*: The assignment prompt explicitly states *"Data can be stored in memory or a local JSON file; no database is required."* Introducing JPA/Hibernate adds heavy ORM overhead, auto-ddl initialization complexity, and unnecessary database dependencies for a lightweight 4-hour assessment. An in-memory `ConcurrentHashMap` repository is faster, cleaner, thread-safe, and zero-dependency.

2. **Rejected: Lombok Annotations (`@Data`, `@AllArgsConstructor`)**:
   - *AI Suggestion*: Add Project Lombok dependency to reduce getter/setter boilerplate code.
   - *Rationale for Rejection*: Adding Lombok introduces external annotation processing requirements and IDE plugin dependencies. Explicit Java getters/setters ensure zero build friction and compatibility across all developer IDEs and command-line environments out of the box.

3. **Rejected: Complex Authentication / Security (Spring Security)**:
   - *AI Suggestion*: Add JWT token authentication or OAuth2 security config.
   - *Rationale for Rejection*: Exceeded the scope of the core assignment requirements and would add unnecessary friction for automated grading scripts testing REST endpoints.
