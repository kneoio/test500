# Candidate Management System

A CRUD application built with Quarkus for managing software developer candidates and their skills.

## Features

- **CRUD Operations**: Create, Read, Update, Delete candidates
- **Skills Management**: Add multiple skills to each candidate
- **Search Functionality**: Search by skill or years of experience
- **Basic Authentication**: Username/password authentication with role-based access
- **H2 Database**: In-memory database with JPA/Hibernate
- **Web Interface**: Modern, responsive web form
- **Test Data**: Pre-populated with sample candidates

## Technology Stack

- **Framework**: Quarkus
- **Database**: H2 (in-memory)
- **ORM**: Hibernate with Panache
- **Security**: Basic Authentication
- **Frontend**: HTML5, CSS3, JavaScript
- **Build Tool**: Maven

## Getting Started

### Prerequisites

- Java 17 or higher
- Maven 3.8+

### Running the Application

1. Clone or navigate to the project directory
2. Run the application:
   ```bash
   mvn quarkus:dev
   ```
3. Open your browser and go to: `http://localhost:8080`

### Default Users

- **Admin User**: username=`admin`, password=`admin` (can create, edit, delete)
- **Regular User**: username=`user`, password=`user` (read-only access)

## API Endpoints

### Authentication Required

All endpoints require Basic Authentication.

### Candidate Operations

- `GET /api/candidates` - Get all candidates
- `GET /api/candidates/{id}` - Get candidate by ID
- `POST /api/candidates` - Create new candidate (admin only)
- `PUT /api/candidates/{id}` - Update candidate (admin only)
- `DELETE /api/candidates/{id}` - Delete candidate (admin only)

### Search Operations

- `GET /api/candidates/search/skill/{skill}` - Find candidates by skill
- `GET /api/candidates/search/experience/{years}` - Find candidates with experience greater than specified years

## Database Schema

### Candidates Table
- `id` (Primary Key)
- `firstName`
- `lastName`
- `email` (Unique)
- `phone`
- `bio`
- `yearsOfExperience`

### Skills Table
- `candidate_id` (Foreign Key)
- `skill`

## Sample Data

The application comes pre-loaded with 5 sample candidates:

1. **John Doe** - Full-stack developer (Java, Spring Boot, React, JavaScript, PostgreSQL, Docker)
2. **Jane Smith** - Backend developer (Java, Spring Boot, Microservices, Kubernetes, MongoDB, REST APIs, Apache Kafka)
3. **Mike Johnson** - Frontend specialist (JavaScript, React, Vue.js, HTML5, CSS3, TypeScript, Figma)
4. **Sarah Williams** - DevOps engineer (AWS, Docker, Kubernetes, Terraform, Jenkins, Python, Linux)
5. **David Brown** - Mobile developer (React Native, Flutter, Swift, Kotlin, Firebase, REST APIs)

## Usage

1. **Login**: Use the credentials provided above
2. **View Candidates**: All candidates are displayed in cards
3. **Add Candidate**: Fill out the form and click "Save Candidate"
4. **Edit Candidate**: Click "Edit" on any candidate card
5. **Delete Candidate**: Click "Delete" (admin only)
6. **Search**: Use the search section to filter by skill or experience
7. **Skills**: Add multiple skills by typing and pressing Enter or clicking "Add"

## Development

### Running in Development Mode

```bash
mvn quarkus:dev
```

This enables hot-reload for faster development.

### Building for Production

```bash
mvn clean package
java -jar target/quarkus-app/quarkus-run.jar
```

## Security

- Basic Authentication is enabled
- Role-based access control (admin vs user)
- CORS is enabled for development
- Passwords are stored in plain text (for demo purposes only)

## Notes

- The H2 database is in-memory, so data is lost when the application stops
- This is a demo application and should not be used in production without proper security enhancements
- No automated tests are included as per requirements
