# Batch Management Portal

## Project Overview
**Batch Management Portal** is a full-stack web application built with **Spring Boot**, **MongoDB**, **HTML**, **CSS**, and **JavaScript**. It demonstrates end-to-end communication between a browser-based user interface, a layered Spring MVC REST API, and a NoSQL MongoDB database to create, search, list, update, and delete training batch records and their fee structures.

---

## Features
- **Full CRUD Operations**: Create new batches, display all stored batches, search a batch by ID, update batch name/fees, and delete batches by ID.
- **Health Check Endpoint**: Service availability check endpoint (`GET /check`).
- **Simple Web Interface**: Clean form-based UI displaying live HTTP status codes and formatted JSON responses.
- **Layered Backend Architecture**: Clear separation across Controller, Service, Repository, and Model layers with constructor injection and CORS support.
- **API & Database Documentation**: Dedicated API reference, database schema design, architecture diagram, screenshots, and importable Postman collection.

---

## Technologies Used
- **Backend**: Java 21 (verified with Java 26.0.1), Spring Boot 4.2.0, Spring Web MVC, Spring Data MongoDB, Lombok
- **Frontend**: HTML5, CSS3, Vanilla JavaScript (Fetch API)
- **Database**: MongoDB (`BatchManagementPortal` database, `BatchDetails` collection)
- **Build & Testing**: Apache Maven Wrapper (`Backend/mvnw`), JUnit 5, Mockito, MockMvc
- **API Testing**: Postman (`Postman/Portal.postman_collection.json`)

---

## System Architecture

![Batch Management Portal Architecture](Documentation/Architecture.png)

```mermaid
flowchart TD
    UI["User Interface (Web Browser)"] --> FE["Frontend (Frontend/index.html, style.css, script.js)"]
    FE -->|"HTTP / REST API (JSON)"| CTRL["Spring Boot Controller Layer (BatchEntryController, HealthCheck)"]
    CTRL --> SVC["Service Layer (BatchEntryService)"]
    SVC --> REPO["Repository Layer (BatchEntryRepository)"]
    REPO --> DB[("MongoDB Database (BatchDetails Collection)")]
```

---

## Project Structure

```text
Batch-Management-Portal/
├── Backend/
│   ├── src/
│   │   ├── main/
│   │   │   ├── java/com/BatchManagementPortal/
│   │   │   │   ├── BatchManagementPortalApplication.java
│   │   │   │   ├── controller/
│   │   │   │   │   ├── BatchEntryController.java
│   │   │   │   │   └── HealthCheck.java
│   │   │   │   ├── model/
│   │   │   │   │   └── BatchEntry.java
│   │   │   │   ├── repository/
│   │   │   │   │   └── BatchEntryRepository.java
│   │   │   │   └── service/
│   │   │   │       └── BatchEntryService.java
│   │   │   └── resources/
│   │   │       └── application.properties
│   │   └── test/java/com/BatchManagementPortal/
│   │       ├── BatchManagementPortalApplicationTests.java
│   │       ├── controller/BatchEntryControllerTest.java
│   │       └── service/BatchEntryServiceTest.java
│   ├── .mvn/wrapper/
│   ├── mvnw
│   ├── mvnw.cmd
│   └── pom.xml
├── Frontend/
│   ├── index.html
│   ├── style.css
│   └── script.js
├── Documentation/
│   ├── Architecture.png
│   ├── API-Documentation.md
│   └── Database-Design.md
├── Postman/
│   └── Portal.postman_collection.json
├── Screenshots/
│   ├── Add-Record.png
│   ├── Delete-Record.png
│   ├── Display-Records.png
│   ├── Home-Page.png
│   ├── README.md
│   └── Update-Record.png
├── .gitignore
└── README.md
```

---

## Prerequisites
- **Java Development Kit (JDK)**: Java 21 or newer
- **MongoDB**: Local MongoDB server running on `localhost:27017` (or a custom `MONGODB_URI`)
- **Browser / API Client**: Any modern web browser and optionally Postman

---

## Installation

1. **Clone the repository**
   ```bash
   git clone https://github.com/Aditya-5560/Batch-Management-Portal.git
   cd Batch-Management-Portal
   ```

2. **Configure environment (optional)**
   By default, `Backend/src/main/resources/application.properties` connects to `mongodb://localhost:27017/BatchManagementPortal` on port `8080`. Override via environment variables if needed:
   ```bash
   export MONGODB_URI=mongodb://localhost:27017/BatchManagementPortal
   export SERVER_PORT=8080
   ```

3. **Start MongoDB**
   Ensure `mongod` is running locally on port `27017`.

---

## Execution

Run the Spring Boot backend using the Maven Wrapper inside `Backend/`:

```bash
cd Backend
./mvnw spring-boot:run
```

On Windows:
```cmd
cd Backend
mvnw.cmd spring-boot:run
```

Once started, open `http://localhost:8080/` in your browser (or open `Frontend/index.html` directly via a local static server).

---

## Sample Input and Output

### Health Check (`GET /check`)
```text
Batch Management Portal is Live
```

### Create Batch (`POST /batches`)
**Request Body:**
```json
{
  "name": "Logic Building (LB)",
  "fees": 32000
}
```

**Response (`201 Created`):**
```json
{
  "id": "6b24db90553aac59be195f60",
  "name": "Logic Building (LB)",
  "fees": 32000
}
```

### Update Batch (`PUT /batches/id/6b24db90553aac59be195f60`)
**Request Body:**
```json
{
  "name": "Logic Building & DSA",
  "fees": 35000
}
```

**Response (`200 OK`):**
```json
{
  "id": "6b24db90553aac59be195f60",
  "name": "Logic Building & DSA",
  "fees": 35000
}
```

### Delete Batch (`DELETE /batches/id/6b24db90553aac59be195f60`)
- **Response**: `204 No Content`

For full endpoint specifications, see [API-Documentation.md](Documentation/API-Documentation.md). For schema details, see [Database-Design.md](Documentation/Database-Design.md).

---

## Screenshots

See [Screenshots/README.md](Screenshots/README.md) for details.

### Home Page
![Home Page](Screenshots/Home-Page.png)

### Add Record
![Add Record](Screenshots/Add-Record.png)

### Display Records
![Display Records](Screenshots/Display-Records.png)

### Update Record
![Update Record](Screenshots/Update-Record.png)

### Delete Record
![Delete Record](Screenshots/Delete-Record.png)

---

## Technical Concepts Implemented
- **Spring Boot & Layered Architecture**: Controller, Service, Repository, and Model separation.
- **Dependency Injection & Inversion of Control**: Constructor-based dependency injection across Spring beans.
- **RESTful Web Services**: `@RestController`, `@RequestMapping`, `@GetMapping`, `@PostMapping`, `@PutMapping`, `@DeleteMapping`, `@PathVariable`, `@RequestBody`, and `@CrossOrigin`.
- **ResponseEntity & HTTP Status Semantics**: Returning explicit status codes (`200 OK`, `201 Created`, `204 No Content`, `400 Bad Request`, `404 Not Found`).
- **Spring Data MongoDB**: Document mapping (`@Document`, `@Id`) and `MongoRepository` persistence.
- **Frontend Integration**: Asynchronous JavaScript Fetch API communicating with REST endpoints and rendering live JSON server responses.
- **API Verification**: Importable Postman collection under `Postman/Portal.postman_collection.json`.

---

## Testing

Run the automated JUnit 5, Mockito, and MockMvc test suite from `Backend/`:

```bash
cd Backend
./mvnw test
```

### Verified Test Results
- `BatchManagementPortalApplicationTests` (`1` test): Context load and MongoDB connection smoke test — **Passed**
- `BatchEntryControllerTest` (`7` tests): MockMvc unit tests covering `/check`, `GET /batches`, `GET /batches/id/{myid}` (missing ID `404`), `POST /batches` (`201` and blank-name `400`), `PUT /batches/id/{myid}`, and `DELETE /batches/id/{myid}` — **Passed**
- `BatchEntryServiceTest` (`5` tests): Mockito unit tests covering `saveEntry`, `getAll`, `updateById`, and `deleteById` — **Passed**
- **Total**: `13/13` tests passing (`0` failures, `0` errors, `0` skipped)

---

## Challenges and Learnings
- **ID Serialization Between MongoDB and Frontend**: Mapped `_id` as `@Id private String id` in `BatchEntry` so MongoDB stores native BSON `ObjectId` values while REST responses expose copy-ready 24-character hex strings instead of nested timestamp objects.
- **Partial Updates & Input Validation**: Handled blank fields and negative fee inputs explicitly in `BatchEntryController` and `BatchEntryService` so invalid payloads return `400 Bad Request` and missing records return `404 Not Found`.
- **Frontend-Backend Separation**: Decoupled `Frontend/` and `Backend/` into independent top-level directories with CORS support and relative/localhost API routing.

---

## Limitations
- No authentication or role-based access control is currently enforced on `/batches` endpoints.
- Batch fees and names use basic validation without duplicate-name uniqueness constraints.
- Requires a running MongoDB instance for integration tests (`BatchManagementPortalApplicationTests`) and runtime execution.

---

## Future Enhancements
- Add Spring Security with JWT or role-based authentication for admin vs. student access.
- Add Bean Validation (`jakarta.validation`) annotations and a global `@RestControllerAdvice` exception handler.
- Add search/filter by batch name and fee range plus pagination for large datasets.
- Add Docker Compose configuration for one-command Spring Boot + MongoDB startup.

---

## Author
- **Name**: Aditya Salunkhe
- **GitHub**: [Aditya-5560](https://github.com/Aditya-5560)
- **Email**: salunkheaditya5580@gmail.com

## Acknowledgements
- Built with Spring Boot, Spring Data MongoDB, and Apache Maven.
