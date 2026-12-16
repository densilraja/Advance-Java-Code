# Advance Java Code

Hands-on code from learning advanced Java and the Spring ecosystem, from plain JDBC and
Hibernate up to Spring Boot REST APIs, validation, email OTP, Spring Security with JWT and a
first look at microservices. Each folder is a separate, self-contained project.

> Newer work in progress lives on the [`dummy`](https://github.com/densilraja/Advance-Java-Code/tree/dummy)
> branch (it currently has a few more `OLR_Retail` exercises than `main`).

## Projects

| Folder | What it covers | Stack |
| --- | --- | --- |
| [JDBC](JDBC) | Connecting to MySQL with `DriverManager` and running statements | Java, MySQL Connector/J |
| [Hibernate-Practice](Hibernate-Practice) | Persisting an entity with JPA `EntityManager` and `persistence.xml` | Hibernate ORM, MySQL |
| [practice](practice) | Full CRUD REST API (`/add`, `/getall`, `/put`, `/patch/{id}`, `/delete/{id}` and more) | Spring Boot 4.0, Data JPA, MySQL, Swagger |
| [library_management](library_management) | Book REST API: save, save all, find all, find by id and by price, global exception handler | Spring Boot 3.5, Data JPA, MySQL, Swagger |
| [car](car) | Car REST API with Bean Validation, custom exceptions and a common response wrapper | Spring Boot 4.0, Data JPA, Validation, MySQL, Swagger |
| [movies](movies) | Movie REST API: CRUD, search by name, director and year, validation, and email OTP verification | Spring Boot 3.5, Data JPA, Mail, Validation, MySQL, Swagger |
| [A12_Backup](A12_Backup/A12_Backup) | Product REST API with validation, exception handling and an email OTP endpoint | Spring Boot 4.1, Data JPA, Mail, Validation, MySQL |
| [security](security) | Role-based access (`/admin`, `/user`) with in-memory users | Spring Security 6, Spring Boot 3.5 |
| [spring_security_password_encode](spring_security_password_encode) | Register users with BCrypt-hashed passwords, verify login and issue a JWT | Spring Security, Data JPA, MySQL, JJWT |
| [Security_JWT](Security_JWT) | Stateless JWT authentication: `/user/register`, `/user/login`, and a JWT filter on every request | Spring Boot 3.5, Spring Security, JJWT, MySQL |
| [MicroServices/Day - 1](MicroServices/Day%20-%201) | Two services: `students` calls `marks` (port 8081) over HTTP with `RestTemplate` | Spring Boot |
| [MicroServices/Todo](MicroServices/Todo) | Small Todo REST service with Swagger UI | Spring Boot 4.0, springdoc-openapi |
| [Interview](Interview) | Interview practice: `Comparator`, multithreading (even/odd printer, producer-consumer) | Core Java |
| [OLR_Retail](OLR_Retail) | Coding round practice: Armstrong number, Fibonacci, palindrome, prime, digit sum and more | Core Java |
| Top-level `.java` files | Small demos: streams, functional interfaces, `ConcurrentHashMap`, BCrypt, generating a JWT | Core Java, Spring Security, JJWT |

## Run a Spring Boot project

Requirements: JDK 21 (JDK 17 is enough for the Spring Boot 3.x projects), Maven, and MySQL for
the projects that use a database.

```bash
git clone https://github.com/densilraja/Advance-Java-Code.git
cd Advance-Java-Code/library_management     # or any other project folder

export DB_PASSWORD="<your-mysql-password>"   # see the project's application.properties
mvn spring-boot:run
```

Database settings are in each project's `src/main/resources/application.properties` (or
`.yaml`). Credentials are read from environment variables (`DB_USERNAME`, `DB_PASSWORD`,
and `JWT_SECRET` for `Security_JWT`); see `.env.example` and set your own values before running. Projects with springdoc-openapi expose Swagger UI at
`http://localhost:<port>/swagger-ui.html`.

The plain Java folders (`Interview`, `OLR_Retail`, the top-level files) can be opened in any
IDE and run from their `main` method.

## Notes

- `.metadata/` is Eclipse workspace data and is not needed to run anything.
- These are practice projects written while learning, so they are kept small and focused on
  one concept each.
