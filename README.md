
# UniCourse — University Course Management System

## Project Overview

UniCourse is a web-based university course management system developed as a final project for the Object-Oriented Programming course.

The application allows students to explore available courses, enroll in courses, and manage their enrollments. Teachers can create, update, and delete their courses and manage enrolled students.

The main purpose of this project is to demonstrate object-oriented programming principles, database integration, REST API development, and layered architecture using Java and Spring Boot.

## Features

### Student

- Select a student account
- View available courses
- Search courses by name or code
- View course descriptions and teachers
- Enroll in courses
- Cancel enrollments
- View enrolled courses
- Calculate total academic credits

### Teacher

- Select a teacher account
- View personal courses
- Create new courses
- Update existing courses
- Delete courses
- View enrolled students
- Remove student enrollments
- View course and enrollment statistics

### General Features

- Responsive web design
- Role-based interface
- CRUD operations
- REST API
- Input validation
- Exception handling
- Persistent database storage

## Technologies Used

| Technology | Purpose |
|---|---|
| Java 21+ | Backend development |
| Spring Boot | Application framework |
| Spring Web MVC | REST API |
| Spring JDBC | Database integration |
| JdbcTemplate | SQL operations |
| H2 Database | Data storage |
| Maven | Dependency management |
| HTML5 | Page structure |
| CSS3 | Styling and responsive design |
| JavaScript | Frontend functionality |
| IntelliJ IDEA | Development environment |
| Git and GitHub | Version control |

## Project Architecture

The project follows a layered architecture that separates application responsibilities.

```text
Frontend (HTML, CSS, JavaScript)
              |
              v
         Controller
              |
              v
           Service
              |
              v
    Repository Interface
              |
              v
   Repository Implementation
         (JdbcTemplate)
              |
              v
         H2 Database
```

### Architecture Layers

- **Model:** Represents application entities and their attributes.
- **Repository:** Defines interfaces for database operations.
- **Repository Implementation:** Executes SQL queries using JdbcTemplate.
- **Service:** Contains business logic and validation rules.
- **Controller:** Handles HTTP requests and provides REST API endpoints.
- **Exception:** Handles application errors and returns appropriate responses.
- **Frontend:** Provides interactive interfaces for students and teachers.

## Project Structure

```text
University/
├── src/
│   └── main/
│       ├── java/com/example/University/
│       │   ├── model/
│       │   │   ├── User.java
│       │   │   ├── Course.java
│       │   │   └── Enrollment.java
│       │   ├── repository/
│       │   │   ├── UserRepository.java
│       │   │   ├── UserRepositoryImpl.java
│       │   │   ├── CourseRepository.java
│       │   │   ├── CourseRepositoryImpl.java
│       │   │   ├── EnrollmentRepository.java
│       │   │   └── EnrollmentRepositoryImpl.java
│       │   ├── service/
│       │   │   ├── UserService.java
│       │   │   ├── CourseService.java
│       │   │   └── EnrollmentService.java
│       │   ├── controller/
│       │   │   ├── UserController.java
│       │   │   ├── CourseController.java
│       │   │   └── EnrollmentController.java
│       │   ├── exception/
│       │   │   ├── ResourceNotFoundException.java
│       │   │   └── GlobalExceptionHandler.java
│       │   └── UniversityApplication.java
│       └── resources/
│           ├── static/
│           │   ├── index.html
│           │   ├── student.html
│           │   ├── teacher.html
│           │   ├── style.css
│           │   ├── common.js
│           │   ├── index.js
│           │   ├── student.js
│           │   └── teacher.js
│           ├── application.properties
│           ├── schema.sql
│           └── data.sql
├── pom.xml
└── README.md
```

## Object-Oriented Programming Principles

### Encapsulation

Model classes contain private fields. Getters and setters provide controlled access to object attributes.

### Abstraction

Repository interfaces define database operations without exposing their implementation details.

### Polymorphism

Repository implementations implement common interfaces. Services depend on repository interfaces rather than concrete implementations.

### Object Methods

The model classes implement standard object methods:

- `toString()`
- `equals()`
- `hashCode()`

### Dependency Injection

Spring manages application components and their dependencies through constructor-based dependency injection.

## Database Design

The application uses an H2 relational database with three main tables.

### Users

| Column | Description |
|---|---|
| user_id | Primary key |
| full_name | Full name of the user |
| email | Unique email address |
| role | STUDENT or TEACHER |

### Courses

| Column | Description |
|---|---|
| course_id | Primary key |
| course_code | Unique course code |
| course_name | Name of the course |
| description | Course description |
| credits | Number of academic credits |
| teacher_id | Foreign key referencing users |

### Enrollments

| Column | Description |
|---|---|
| enrollment_id | Primary key |
| user_id | Foreign key referencing users |
| course_id | Foreign key referencing courses |
| enrollment_date | Date of enrollment |

### Entity Relationships

- One teacher can manage multiple courses (One-to-Many).
- One student can have multiple enrollments (One-to-Many).
- One course can have multiple enrollments (One-to-Many).
- Multiple students can enroll in multiple courses (Many-to-Many).

The enrollments table connects students and courses.

```mermaid
erDiagram
    USERS ||--o{ COURSES : teaches
    USERS ||--o{ ENROLLMENTS : enrolls
    COURSES ||--o{ ENROLLMENTS : contains

    USERS {
        int user_id PK
        string full_name
        string email UK
        string role
    }

    COURSES {
        int course_id PK
        string course_code UK
        string course_name
        string description
        int credits
        int teacher_id FK
    }

    ENROLLMENTS {
        int enrollment_id PK
        int user_id FK
        int course_id FK
        date enrollment_date
    }
```

An additional technical table, `seed_state`, prevents initial demonstration records from being recreated after deletion.

## REST API Endpoints

### Users API

| Method | Endpoint | Description |
|---|---|---|
| GET | /api/users | Get all users |
| GET | /api/users/{id} | Get user by ID |
| POST | /api/users | Create a user |
| PUT | /api/users/{id} | Update a user |
| DELETE | /api/users/{id} | Delete a user |

### Courses API

| Method | Endpoint | Description |
|---|---|---|
| GET | /api/courses | Get all courses |
| GET | /api/courses/{id} | Get course by ID |
| POST | /api/courses | Create a course |
| PUT | /api/courses/{id} | Update a course |
| DELETE | /api/courses/{id} | Delete a course |

### Enrollments API

| Method | Endpoint | Description |
|---|---|---|
| GET | /api/enrollments | Get all enrollments |
| GET | /api/enrollments/{id} | Get enrollment by ID |
| POST | /api/enrollments | Create an enrollment |
| PUT | /api/enrollments/{id} | Update an enrollment |
| DELETE | /api/enrollments/{id} | Delete an enrollment |

### Example Request

Create a new course:

```http
POST /api/courses
Content-Type: application/json
```

```json
{
    "courseCode": "CS104",
    "courseName": "Software Engineering",
    "description": "Introduction to software engineering",
    "credits": 5,
    "teacherId": 2
}
```

## Business Logic and Validation

The application implements the following business rules:

- Only students can enroll in courses.
- Courses must be assigned to teachers.
- Students cannot enroll in the same course twice.
- Course credits must be positive.
- Course codes must be unique.
- Required fields cannot be empty.
- Deleting a course removes its related enrollments.

Custom exceptions and global exception handling provide meaningful error responses.

## Installation and Running

### Requirements

- JDK 21 or higher
- Maven or Maven Wrapper
- IntelliJ IDEA or another Java IDE
- Web browser

### Step 1: Open the Project

Open the project folder in IntelliJ IDEA.

### Step 2: Install Dependencies

Maven automatically downloads the required dependencies from `pom.xml`.

### Step 3: Run the Application

Using Maven:

```bash
mvn spring-boot:run
```

Using Maven Wrapper on Windows:

```powershell
.\mvnw.cmd spring-boot:run
```

Alternatively, run `UniversityApplication.java` from IntelliJ IDEA.

### Step 4: Open the Website

Open the following address in a web browser:

http://localhost:8080

Select the Student or Teacher role and choose an available account.

## Database Configuration

The database configuration is located in:

```text
src/main/resources/application.properties
```

```properties
spring.application.name=university
spring.datasource.url=jdbc:h2:file:./data/unicourse_demo
spring.datasource.username=sa
spring.datasource.password=
spring.sql.init.mode=always
server.port=8080
```

The database is initialized automatically using `schema.sql` and `data.sql`.

The file-based H2 database preserves data after application restarts.

## Testing

The following functionality was manually tested:

- Student and teacher account selection
- Course searching
- Course creation, updating, and deletion
- Student enrollment and cancellation
- Duplicate enrollment prevention
- Credit calculation
- Synchronization between student and teacher interfaces
- Database persistence after application restart
- Responsive layout
- Browser console errors

## Limitations

This project is designed for educational purposes and local demonstration.

Account selection is not secure authentication. The application does not implement password-based authentication or server-side role-based access control and should not be deployed publicly with real student data.

## Author

**Aigerim Sheishembekova**

- University: Ala-Too International University
- Major: Computer Science
- Year: Second-year student
- GitHub: [aiigwes](https://github.com/aiigwes)

## Conclusion

UniCourse demonstrates the practical implementation of Java, object-oriented programming, relational databases, REST APIs, and frontend development.

The project combines a structured backend architecture with a responsive and user-friendly interface for university course management.
