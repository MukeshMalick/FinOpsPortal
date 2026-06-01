# Backend (Spring Boot)

Instructions to build and run the Spring Boot backend.

Requirements:
- Java 17+
- Maven
- MySQL running and configured in `application.properties` or via environment variables

Local run:

```bash
cd backend
mvn spring-boot:run
```

Docker build and run:

```bash
cd backend
docker build -t finops-backend .
docker run --rm -p 8080:8080 \
  -e SPRING_DATASOURCE_URL="jdbc:mysql://mysql-host:3306/finops?useSSL=false&allowPublicKeyRetrieval=true&serverTimezone=UTC" \
  -e SPRING_DATASOURCE_USERNAME=root \
  -e SPRING_DATASOURCE_PASSWORD=password \
  -e SECURITY_JWT_SECRET=ReplaceThisWithASecureSecretKey \
  finops-backend
```

Docker Compose:

```bash
cd backend
docker compose up --build
```

This starts:
- `mysql` on port `3306`
- `ldap` on port `389`
- `backend` on port `8080`

The backend service is configured to use the Compose service host names for MySQL and LDAP.

The LDAP service is preloaded with example users and groups under `dc=example,dc=com` and uses `cn=admin,dc=example,dc=com` / `admin`.
