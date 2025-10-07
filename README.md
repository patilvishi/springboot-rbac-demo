# Spring Boot JWT Authentication

Simple demo of stateless JWT authentication in Spring Boot.

## Run
```bash
./mvnw spring-boot:run

## Endpoints

POST /auth/login
	Request JSON:

		{"username":"admin","password":"secret"}


	Response:

		{"token":"<jwt-token>"}


GET /hello
	Make request with header:

	Authorization: Bearer <jwt-token>

Demo credentials (for this sample)

username: admin
password: secret