# DockerP02

A simple Spring Boot REST API for managing student records, backed by MySQL and fully containerized with Docker and Docker Compose.

## Tech Stack

- **Java 21**
- **Spring Boot 4.0.6** (Web MVC, Spring Data JPA)
- **MySQL 8**
- **Maven** (with Maven Wrapper)
- **Docker / Docker Compose**

## Project Structure

```
DockerP02/
├── src/main/java/com/cfs/dockerp02/
│   ├── DockerP02Application.java   # Application entry point
│   ├── controller/
│   │   └── StudentController.java  # REST endpoints
│   ├── entity/
│   │   └── Student.java            # JPA entity
│   └── repo/
│       └── StudentRepo.java        # Spring Data JPA repository
├── src/main/resources/
│   └── application.properties      # App configuration
├── Dockerfile                      # App container image definition
├── docker-compose.yml              # Multi-container orchestration (app + MySQL)
├── pom.xml                         # Maven project configuration
├── mvnw / mvnw.cmd                 # Maven wrapper scripts
```

## API Endpoints

| Method | Endpoint             | Description              |
|--------|-----------------------|--------------------------|
| GET    | `/api/students`       | Retrieve all students    |
| POST   | `/api/students/save`  | Create a new student     |

### Student Entity

```json
{
  "id": 1,
  "name": "John Doe",
  "course": "Computer Science"
}
```

## Running with Docker Compose (Recommended)

This spins up both the Spring Boot application and a MySQL database container.

1. **Build the application JAR:**
   ```bash
   ./mvnw clean package -DskipTests
   ```

2. **Start the containers:**
   ```bash
   docker-compose up --build
   ```

3. The app will be available at `http://localhost:9090`, and MySQL will be exposed on port `3307`.

4. **Stop the containers:**
   ```bash
   docker-compose down
   ```

   To also remove the persisted database volume:
   ```bash
   docker-compose down -v
   ```

### Docker Compose Services

- **mysql-db** – MySQL 8 database, exposed on host port `3307`, with a health check and persistent volume (`mysql_data`).
- **springboot-app** – The Spring Boot application, built from the local `Dockerfile`, exposed on host port `9090`, and configured to wait until MySQL is healthy before starting.

## Running Locally (Without Docker)

1. Ensure you have a MySQL instance running locally on port `3307` with a database named `dockerdbp02` (or update `application.properties` accordingly).

2. Build and run:
   ```bash
   ./mvnw spring-boot:run
   ```

3. Configuration defaults (overridable via environment variables):
   - `SPRING_DATASOURCE_URL` → `jdbc:mysql://localhost:3307/dockerdbp02?createDatabaseIfNotExist=true`
   - `SPRING_DATASOURCE_USERNAME` → `root`
   - `SPRING_DATASOURCE_PASSWORD` → `root`

## Building the Docker Image Manually

```bash
./mvnw clean package -DskipTests
docker build -t dockerp02 .
docker run -p 8080:8080 dockerp02
```

> Note: The `Dockerfile` exposes port `8080` internally, while `docker-compose.yml` maps the app to host port `9090`.

## Example Usage

**Get all students:**
```bash
curl http://localhost:9090/api/students
```

**Create a student:**
```bash
curl -X POST http://localhost:9090/api/students/save \
  -H "Content-Type: application/json" \
  -d '{"name": "Jane Smith", "course": "Data Science"}'
```

## License
https://github.com/mohitpawar61
