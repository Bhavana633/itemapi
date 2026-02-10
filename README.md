# Item Management REST API (Spring Boot)

This is a simple Java backend application developed using Spring Boot.
It provides REST APIs to manage items.

The application stores data in memory.

---

## Technologies Used

- Java 17
- Spring Boot
- Maven

---

## How to Run the Application

1. Open the project in Eclipse.
2. Open:

   src/main/java/com/example/itemapi/ItemapiApplication.java

3. Right click → Run As → Java Application

The application runs at:

http://localhost:8080

---

## Item Fields

Each item contains:

- id
- name
- description

---

## API Endpoints

### Add Item

POST /items

Request body:

{
  "name": "Book",
  "description": "Java book"
}

---

### Get Item By Id

GET /items/{id}

Example:

GET /items/1

---

## Validation

Name and description are required.
Empty values are not allowed.

---

## Storage

Items are stored using an in-memory ArrayList.
No database is used.

---

## Testing using curl

Add item:

curl -X POST http://localhost:8080/items -H "Content-Type: application/json" -d '{"name":"Book","description":"Java book"}'

Get item:

curl http://localhost:8080/items/1

---

## Project Structure

com.example.itemapi
- controller
- service
- model
