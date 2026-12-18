# API Documentation — Batch Management Portal

## Base URL
```text
http://localhost:8080
```

All endpoints return JSON payloads (except `/check`, which returns plain text).

---

## Endpoints Summary

| Method | Endpoint | Description | Success Status | Error Status |
| :--- | :--- | :--- | :---: | :---: |
| `GET` | `/check` | Health check to verify the API server is running | `200 OK` | — |
| `POST` | `/batches` | Create a new batch record | `201 Created` | `400 Bad Request` |
| `GET` | `/batches` | Retrieve all batch records | `200 OK` | — |
| `GET` | `/batches/id/{myid}` | Retrieve a single batch record by ID | `200 OK` | `404 Not Found` |
| `PUT` | `/batches/id/{myid}` | Update an existing batch record by ID | `200 OK` | `400 Bad Request`, `404 Not Found` |
| `DELETE` | `/batches/id/{myid}` | Delete a batch record by ID | `204 No Content` | `404 Not Found` |

---

## Endpoint Details

### 1. Health Check
- **Method & Path**: `GET /check`
- **Response (`200 OK`)**:
```text
Batch Management Portal is Live
```

---

### 2. Create a Batch
- **Method & Path**: `POST /batches`
- **Headers**: `Content-Type: application/json`
- **Request Body**:
```json
{
  "name": "Pre-Placement Activity (PPA)",
  "fees": 30000
}
```
- **Validation Rules**:
  - `name` must be non-null and non-blank.
  - `fees` must be non-null and greater than or equal to `0`.
- **Response (`201 Created`)**:
```json
{
  "id": "675a10000000000000000001",
  "name": "Pre-Placement Activity (PPA)",
  "fees": 30000
}
```
- **Error Response (`400 Bad Request`)**: Empty body when validation fails.

---

### 3. Get All Batches
- **Method & Path**: `GET /batches`
- **Response (`200 OK`)**:
```json
[
  {
    "id": "675a10000000000000000001",
    "name": "Pre-Placement Activity (PPA)",
    "fees": 30000
  },
  {
    "id": "675a10000000000000000002",
    "name": "Logic Building (LB)",
    "fees": 32000
  }
]
```

---

### 4. Get Batch by ID
- **Method & Path**: `GET /batches/id/{myid}`
- **Path Parameter**: `myid` — MongoDB document ID string.
- **Response (`200 OK`)**:
```json
{
  "id": "675a10000000000000000001",
  "name": "Pre-Placement Activity (PPA)",
  "fees": 30000
}
```
- **Error Response (`404 Not Found`)**: Returned when no batch exists with the given ID.

---

### 5. Update Batch by ID
- **Method & Path**: `PUT /batches/id/{myid}`
- **Headers**: `Content-Type: application/json`
- **Path Parameter**: `myid` — MongoDB document ID string.
- **Request Body**:
```json
{
  "name": "PPA Advanced",
  "fees": 34000
}
```
- **Notes**: Blank `name` or omitted `fees` leaves the existing field value unchanged; negative `fees` returns `400 Bad Request`.
- **Response (`200 OK`)**:
```json
{
  "id": "675a10000000000000000001",
  "name": "PPA Advanced",
  "fees": 34000
}
```
- **Error Responses**: `400 Bad Request` (invalid payload) or `404 Not Found` (ID does not exist).

---

### 6. Delete Batch by ID
- **Method & Path**: `DELETE /batches/id/{myid}`
- **Path Parameter**: `myid` — MongoDB document ID string.
- **Response (`204 No Content`)**: Record deleted successfully.
- **Error Response (`404 Not Found`)**: Returned when no batch exists with the given ID.

