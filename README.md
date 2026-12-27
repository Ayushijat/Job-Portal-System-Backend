# Job Portal System – Backend

A RESTful Job Portal Backend built using Java, Spring Boot, Spring Security, JWT Authentication, and MongoDB.

The application provides secure APIs for job seekers and recruiters to manage job listings, applications, and saved jobs.

## Technologies Used

- Java 24
- Spring Boot 4
- Spring Security
- JWT Authentication
- MongoDB
- Spring Data MongoDB
- Maven
- Swagger / OpenAPI
- BCrypt Password Encoding
- Postman

## Key Features

### Authentication and Security
- User registration and login.
- JWT-based authentication.
- BCrypt password hashing.
- Role-based authorization.
- Separate permissions for Job Seekers and Recruiters.

### Job Management
- Create, retrieve, update, and delete job listings.
- Recruiter ownership validation.
- Search jobs by keyword.
- Filter by location, job type, and experience.
- Pagination and sorting.

### Application Management
- Apply for available jobs.
- Prevent duplicate applications.
- View personal applications.
- Recruiters can view applications for their jobs.
- Update application status:
  - APPLIED
  - SHORTLISTED
  - REJECTED
  - HIRED

### Saved Jobs
- Bookmark job listings.
- View saved jobs.
- Remove saved jobs.
- Prevent duplicate bookmarks.

### Additional Features
- Centralized exception handling.
- Request validation.
- REST API documentation using Swagger UI.

## Project Structure

```text
src/main/java/com/example/jobportal/
├── config/
├── controller/
├── dto/
├── exception/
├── model/
├── repository/
├── security/
└── service/
```

## Installation and Setup

### Prerequisites

- Java 24
- Maven
- MongoDB
- Git

### 1. Clone the repository

```bash
git clone YOUR_GITHUB_REPOSITORY_URL
cd job-portal-backend
```

### 2. Configure MongoDB and JWT

Configure your local `application.properties` or environment variables.

Example configuration:

```properties
spring.data.mongodb.uri=${MONGODB_URI}
jwt.secret=${JWT_SECRET}
jwt.expiration=86400000
```

Use a strong JWT secret of at least 32 bytes. Never commit actual secrets.

### 3. Run the application

```bash
mvn clean install
mvn spring-boot:run
```

The backend runs at:

```text
http://localhost:8080
```

## API Documentation

Swagger UI:

```text
http://localhost:8080/swagger-ui.html
```

Open Swagger UI to explore and test the available REST APIs.

## Main API Endpoints

| Feature | HTTP Method | Endpoint |
|---|---|---|
| Register | POST | `/api/auth/register` |
| Login | POST | `/api/auth/login` |
| Create Job | POST | `/api/jobs` |
| Get Jobs | GET | `/api/jobs` |
| Search Jobs | GET | `/api/jobs/search` |
| Apply for Job | POST | `/api/applications/jobs/{jobId}` |
| My Applications | GET | `/api/applications/my` |
| Recruiter Applications | GET | `/api/applications/recruiter` |
| Save Job | POST | `/api/saved-jobs/{jobId}` |
| View Saved Jobs | GET | `/api/saved-jobs` |
| Remove Saved Job | DELETE | `/api/saved-jobs/{jobId}` |

Protected endpoints require a valid JWT access token and appropriate user role.

## Security

- Stateless authentication using JWT.
- Passwords stored using BCrypt hashing.
- Role-based endpoint protection.
- Ownership checks for recruiter operations.
- Validation of incoming requests.

## Future Enhancements

- Resume file uploads.
- Email notifications.
- Advanced job recommendations.
- Redis caching.
- Kafka-based event processing.
- Automated integration testing.

## Author

**Aayushi Jat**

GitHub: https://github.com/Ayushijat

LinkedIn: https://linkedin.com/in/aayushi-jat-63b24532a
