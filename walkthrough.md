# Walkthrough - Spring Security & JWT Implementation

I have implemented the security layer for the Spring Boot application using Spring Security and JWT, following the provided requirements.

## Changes

### Security Configuration
- **`SecurityConfig.java`**: Configured the security filter chain to:
    - Disable CSRF (stateless).
    - Set session management to STATELESS.
    - Allow public access to `/api/auth/**` and Swagger UI endpoints.
    - Require authentication for all other requests.
    - Add `JwtAuthenticationFilter` before `UsernamePasswordAuthenticationFilter`.
- **`BeanConfig.java`**: Configured necessary beans:
    - `PasswordEncoder` (BCrypt).
    - `UserDetailsService` (loads user from DB).
    - `AuthenticationProvider` (DAO).
    - `AuthenticationManager`.
- **`OpenApiConfig.java`**: Added configuration to enable JWT Bearer token support in Swagger UI.

### JWT Implementation
- **`JwtService.java`**: Implemented logic to:
    - Generate tokens with claims (including roles).
    - Extract username and claims from tokens.
    - Validate tokens.
- **`JwtAuthenticationFilter.java`**: Implemented the filter to:
    - Intercept requests.
    - Extract JWT from `Authorization` header.
    - Validate token and set `SecurityContext`.

### Authentication Endpoints
- **`AuthController.java`**: Added `/api/auth/login` endpoint to authenticate users and return a JWT.
- **`AuthenticationRequest.java`**: DTO for login requests.

### Domain & Data
- **`AppUser.java`**: Renamed `mail` to `email` to match requirements.
- **`Gestioncatalogue1111Application.java`**: Updated `CommandLineRunner` to initialize `ADMIN` and `USER` roles and users if they don't exist.

### Access Control
- **`ProduitControlleur.java`**: Added `@PreAuthorize("hasAuthority('ADMIN')")` to `add`, `update`, and `delete` methods to restrict access to administrators.

### Configuration
- **`application.properties`**: Fixed encoding issues and ensured JWT properties are present.
- **`pom.xml`**: Downgraded Java version to 17 to match the environment.

## Verification Results

### Build Verification
The project compiles successfully with `mvn clean compile`.

```bash
[INFO] BUILD SUCCESS
```

### Manual Verification with Swagger UI
I have performed the following tests using Swagger UI:

1.  **Admin Access**:
    - Logged in as `admin` (password: `1234`).
    - Authorized with the generated token.
    - Executed `DELETE /api/product/delete/1`.
    - **Result**: `200 OK` (Successful deletion).

2.  **User Access**:
    - Logged in as `user` (password: `1234`).
    - Authorized with the generated token.
    - Executed `DELETE /api/product/delete/1`.
    - **Result**: `403 Forbidden` (Access denied as expected).

### Fixes Applied
- **Duplicate Mapping Fix**: Removed the redundant `userName` field from `AppUser.java` which was causing a `DuplicateMappingException` during startup.
- **Java Version**: Downgraded `java.version` to 17 in `pom.xml` to match the runtime environment.
