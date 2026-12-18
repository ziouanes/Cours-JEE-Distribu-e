# Distributed JEE Course: Web Services and SOA

Course and lab material for a distributed Java EE module. The repository contains the course slides (PDF, in French) on web services and SOA architectures, and **demoRS**, a Spring Boot lab project that exposes a student, professor and course management API over REST.

## Course Content

The PDF slides cover:

- Part 1, distribution technologies: SOAP web services and RESTful web services
- Part 2, SOA architectures: introduction, SOA characteristics and the SOA approach

## demoRS: Spring Boot REST Lab

The lab compares two ways of building a REST API on the same data model:

- a hand-written Spring MVC controller (`/std`), the Spring version of an earlier JAX-RS `StudentRest` class
- repositories exposed automatically by **Spring Data REST** (`/api/...`)

It also adds a small business service layer (`/service/...`).

### Features

- JPA entities `Student`, `Professor` and `Course` mapped to the `STUDENTS`, `PROFESSORS`, `COURSES` and `COURSE_STUDENT` tables
  - a course has one professor (many-to-one) and many students (many-to-many)
- Spring Data REST CRUD endpoints for students, professors and courses, with paging and sorting
- Custom search queries: students by first name or last name, professors by speciality, courses by title, professor or student
- `full` projection that returns a course with its professor and students inline
- Entity ids exposed in the JSON responses and CORS enabled for all origins
- Spring MVC controller with list, get, add, partial update and delete operations on students
- Business services:
  - tuition total at 4000 per student, for all students or for one course
  - VAT (TVA) at 10% and the amount including tax (TTC)
  - a summary combining the student count, total, VAT and TTC
- Sample data (students, professors and courses) inserted on the first start when the tables are empty
- Bruno collection covering every endpoint

### Tech Stack

- Java 21
- Spring Boot 3.4.1 (Web, Data JPA, Data REST)
- Hibernate (MySQL dialect)
- MySQL (`mysql-connector-j`)
- Maven
- Bruno (API testing)

### Project Structure

```
demoRS/
├── pom.xml
├── src/main/java/com/example/demors/
│   ├── DemoRsApplication.java       # Entry point and sample data
│   ├── config/RestConfig.java       # Exposes ids, registers the projection, CORS
│   ├── entities/                    # Student, Professor, Course
│   ├── projections/CourseFull.java  # "full" projection for courses
│   ├── repositories/                # Spring Data REST repositories
│   ├── service/                     # IStudentService, StudentServiceImpl
│   └── web/                         # StudentRestController (/std), ServiceController (/service)
├── src/main/resources/application.properties
└── bruno/                           # Bruno collection (Courses, Data REST, Professors, Services, Std Controller)
```

### Getting Started

#### Prerequisites

- JDK 21
- Maven
- A running MySQL server

#### Configuration

Edit `demoRS/src/main/resources/application.properties` and set your database URL, username and password (`spring.datasource.*`). The URL uses `createDatabaseIfNotExist=true` and `spring.jpa.hibernate.ddl-auto=update`, so the database and tables are created on start-up. The server listens on port **8095**, and Spring Data REST endpoints are served under `/api`.

#### Run

```bash
cd demoRS
mvn spring-boot:run
```

Or build and run the JAR:

```bash
cd demoRS
mvn clean package
java -jar target/demoRS-0.0.1-SNAPSHOT.jar
```

### Usage

Base URL: `http://localhost:8095`

#### Spring Data REST (`/api`)

| Method | Endpoint | Description |
|---|---|---|
| GET, POST | `/api/students` | List (paged) or add students |
| GET, PUT, PATCH, DELETE | `/api/students/{id}` | Read, replace, update or delete a student |
| GET | `/api/students?page=0&size=2&sort=firstNameStudent,asc` | Paging and sorting |
| GET | `/api/students/search/byFirstName?name=...` | Search by first name (contains, case-insensitive) |
| GET | `/api/students/search/findByLastNameStudent?lastName=...` | Search by exact last name |
| GET, POST | `/api/professors` | List or add professors |
| GET, PUT, PATCH, DELETE | `/api/professors/{id}` | Manage one professor |
| GET | `/api/professors/search/findBySpecialityProf?speciality=...` | Professors by speciality |
| GET, POST | `/api/courses` | List or add courses |
| GET, PUT, PATCH, DELETE | `/api/courses/{id}` | Manage one course |
| GET | `/api/courses/{id}?projection=full` | Course with its professor and students inline |
| GET, PUT | `/api/courses/{id}/professor` | Get or change the course's professor (`text/uri-list` body) |
| GET, POST | `/api/courses/{id}/students` | List or add the course's students (`text/uri-list` body) |
| DELETE | `/api/courses/{id}/students/{studentId}` | Remove a student from a course |
| GET | `/api/courses/search/byTitle?title=...` | Courses by title |
| GET | `/api/courses/search/byProfessor?id=...` | Courses of a professor |
| GET | `/api/courses/search/byStudent?id=...` | Courses of a student |

#### Spring MVC controller (`/std`)

| Method | Endpoint | Description |
|---|---|---|
| GET | `/std` | Test message |
| GET | `/std/all` | All students |
| GET | `/std/{id}` | One student |
| POST | `/std/add` | Add a student, returns the updated list |
| PATCH | `/std/{id}` | Partial update, returns the updated list |
| DELETE | `/std/{id}` | Delete a student, returns the updated list |

#### Business services (`/service`)

| Method | Endpoint | Description |
|---|---|---|
| GET | `/service/students/total` | Number of students x 4000 |
| GET | `/service/courses/{id}/total` | Students of one course x 4000 (404 if the course does not exist) |
| GET | `/service/tva?amount=4000` | VAT at 10% and amount including tax |
| GET | `/service/summary` | Student count, total, VAT and total including tax |

#### Testing with Bruno

Open the `demoRS/bruno` folder in Bruno (**Open Collection**). The `baseUrl` variable is defined in `collection.bru` and in the `local` environment (`http://localhost:8095`). Requests are grouped in the folders **Courses**, **Data REST**, **Professors**, **Services** and **Std Controller**.
