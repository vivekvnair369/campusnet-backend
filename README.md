# CampusNet Backend

This is the production-ready REST API backend for the **CampusNet** platform, built using Java 21 and Spring Boot. It provides secure JWT authentication, profile management, and a robust, transaction-safe multi-disciplinary team formation and join request system.

---

## Technology Stack

- **Language**: Java 21
- **Framework**: Spring Boot 3.3.2 (Spring Security, Spring Data JPA)
- **Database**: MySQL 8.x
- **Build Tool**: Maven 3.x
- **Migration**: Flyway
- **Documentation**: OpenAPI / Swagger UI
- **Authentication**: JWT (JSON Web Tokens) with BCrypt password hashing

---

## Directory Structure

```text
src/main/java/com/campusnet/
 ├── CampusNetApplication.java
 ├── config/
 │    ├── SecurityConfig.java
 │    ├── CorsConfig.java
 │    └── OpenApiConfig.java
 ├── security/
 │    ├── JwtService.java
 │    ├── JwtAuthenticationFilter.java
 │    ├── CustomUserDetailsService.java
 │    └── SecurityConstants.java
 ├── controller/
 │    ├── AuthController.java
 │    ├── UserController.java
 │    ├── ProfileController.java
 │    ├── EventController.java
 │    ├── TeamController.java
 │    └── JoinRequestController.java
 ├── service/
 │    ├── AuthService.java
 │    ├── UserService.java
 │    ├── ProfileService.java
 │    ├── EventService.java
 │    ├── TeamService.java
 │    └── JoinRequestService.java
 ├── repository/
 │    ├── UserRepository.java
 │    ├── ProfileRepository.java
 │    ├── EventRepository.java
 │    ├── TeamRepository.java
 │    ├── TeamMemberRepository.java
 │    ├── JoinRequestRepository.java
 │    └── SkillRepository.java
 ├── entity/
 │    ├── User.java
 │    ├── Profile.java
 │    ├── Skill.java
 │    ├── Event.java
 │    ├── Team.java
 │    ├── TeamMember.java
 │    └── JoinRequest.java
 ├── dto/
 │    ├── auth/
 │    ├── user/
 │    ├── profile/
 │    ├── event/
 │    ├── team/
 │    └── joinrequest/
 ├── exception/
 │    ├── GlobalExceptionHandler.java
 │    └── ResourceNotFoundException.java (etc.)
 ├── mapper/
 │    ├── UserMapper.java
 │    └── (etc.)
 └── enums/
      ├── Role.java
      ├── JoinRequestStatus.java
      ├── TeamMemberRole.java
      └── EventStatus.java
```

---

## Local Setup

### 1. Database Creation
Create a local MySQL database named `campusnet`:
```sql
CREATE DATABASE campusnet;
```

### 2. Environment Variables Configuration
Copy the `.env.example` file to `.env` (or configure your IDE environment variables):
```properties
DB_URL=jdbc:mysql://localhost:3306/campusnet?createDatabaseIfNotExist=true&useSSL=false&allowPublicKeyRetrieval=true&serverTimezone=UTC
DB_USERNAME=root
DB_PASSWORD=your_root_password
JWT_SECRET=404E635266556A586E3272357538782F413F4428472B4B6250645367566B5970
JWT_EXPIRATION=86400000
FRONTEND_URL=http://localhost:5173
PORT=8080
```

### 3. Build the Application
Compile the codebase and run tests using Maven:
```bash
mvn clean package
```

### 4. Running the Backend
Run the application using the Spring Boot plugin:
```bash
mvn spring-boot:run
```
The server will start on port `8080` (or the customized `PORT` variable). On startup, Flyway automatically runs database migrations (`V1__init_schema.sql` and `V2__seed_dev_data.sql`).

---

## API Documentation & Testing

### Swagger UI URL
After starting the backend application, you can view the interactive OpenAPI documentation at:
```text
http://localhost:8080/swagger-ui/index.html
```
*Note: To test protected endpoints in Swagger UI, click **Authorize** and input your JWT token prefixed by `Bearer `.*

### Postman Collection
The file `docs/CampusNet-API.postman_collection.json` can be imported into Postman. It contains predefined requests for:
- Registration & Login
- User and Profile updates
- Fetching Events and Teams
- Sending, Accepting, Rejecting, and Cancelling Join Requests.

---

## Key Business Logic Enforced

1. **No Direct Joining**: A user can never directly join a team workspace without sending a join request first.
2. **Leader Controls**: Only the registered Leader of a team can accept or reject pending requests.
3. **Validation Rules**:
   - Applicant cannot join a team they are already a member or leader of.
   - Duplicate pending requests to the same team are rejected.
   - Cannot exceed team capacity (`maxTeamMembers`).
4. **Concurrency Safety**: Actions updating team membership are wrapped in transaction rollbacks (`@Transactional`) to prevent state corruption.
