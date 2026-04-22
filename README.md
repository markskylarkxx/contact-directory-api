# Contact Directory API

A RESTful Contact Directory API built with Spring Boot 3.x that allows users to manage a personal address book with full CRUD operations, search, filtering, and pagination.

##  Project Description

This API provides a complete backend solution for managing contacts in an address book. Users can:
- Add new contacts with validation
- View and search contacts by name, email, or group
- Update existing contact details
- Delete contacts
- Filter contacts by group (FAMILY, FRIEND, WORK, OTHER)
- Search contacts case-insensitively across first name, last name, and email
- Paginate through large contact lists

##  Technology Stack

- **Java 17** - Core programming language
- **Spring Boot 3.1.5** - Application framework
- **Spring Data JPA** - Database access and ORM
- **H2 Database** - In-memory database (can be switched to any relational DB)
- **Spring Validation** - Input validation
- **SpringDoc OpenAPI** - API documentation and Swagger UI
- **Maven** - Dependency management and build tool
- **JUnit 5 & Mockito** - Unit testing

##  Prerequisites

- JDK 17 or later
- Maven 3.6+
- Your favorite IDE (IntelliJ IDEA, Eclipse, VS Code)

## How to Build the Project

### Using Maven

# Clone the repository (if applicable)
git clone <repository-url>
cd contact-directory-api

# Clean and build the project
mvn clean install

# Skip tests during build (if needed)
mvn clean install -DskipTests




1. Swagger UI (Interactive API Documentation)
Open your browser and go to:
http://localhost:8080/swagger-ui.html


2. Test with cURL commands:
Create a contact:

curl -X POST http://localhost:8080/api/contacts \
  -H "Content-Type: application/json" \
  -d '{
    "firstName": "Mark",
    "lastName": "Kene",
    "email": "mark.kene@gmail.com",
    "phoneNumber": "09034568923",
    "group": "FRIEND"
  }'
  
  
Create another contact:
curl -X POST http://localhost:8080/api/contacts \
  -H "Content-Type: application/json" \
  -d '{
    "firstName": "Jane",
    "lastName": "Ifeoma",
    "email": "jane.ifeoma@gmail.com",
    "phoneNumber": "07034786734",
    "group": "WORK"
  }'
  
Get all contacts:
curl "http://localhost:8080/api/contacts"


Search contacts:
curl "http://localhost:8080/api/contacts?search=joh"


Filter by group:
curl "http://localhost:8080/api/contacts?group=FRIEND"


Get contact by ID:
curl "http://localhost:8080/api/contacts/1"

Update a contact:
curl -X PUT http://localhost:8080/api/contacts/1 \
  -H "Content-Type: application/json" \
  -d '{
    "firstName": "Mark",
    "lastName": "Updated",
    "email": "mark.updated@gmail.com",
    "phoneNumber": "1112223333",
    "group": "FAMILY"
  }'
  
  
Delete a contact:
curl -X DELETE http://localhost:8080/api/contacts/1

3. H2 Database Console

http://localhost:8080/h2-console
JDBC URL: jdbc:h2:mem:contactdb

Username: sa

Password: (leave empty)

4. Test with Pagination:
curl "http://localhost:8080/api/contacts?page=0&size=5&sort=firstName&direction=asc"
