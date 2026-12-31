# Quarkus Demo — Learning Project

A hands-on learning project for exploring [Quarkus](https://quarkus.io/), the Supersonic Subatomic Java framework: REST endpoints, dev mode with live coding, and JVM/native packaging.

## What this covers

- Bootstrapping a Quarkus application with Maven
- Writing REST resources
- Dev mode with live reload and the Quarkus Dev UI
- Packaging as a JVM application and as a native executable

## Tech stack

- Java
- Quarkus
- Maven (wrapper included)

## Running in dev mode

```bash
./mvnw compile quarkus:dev
```

- Application: http://localhost:8080
- Dev UI (dev mode only): http://localhost:8080/q/dev/

## Packaging

```bash
./mvnw package
java -jar target/quarkus-app/quarkus-run.jar
```

Native executable (requires GraalVM, or use a container build):

```bash
./mvnw package -Dnative
# or, without a local GraalVM install:
./mvnw package -Dnative -Dquarkus.native.container-build=true
./target/*-runner
```

## Related projects

- [Feedback_Feature_Application](https://github.com/Rushi-Jadhav-30/Feedback_Feature_Application) — Quarkus + PostgreSQL feedback API
- [Quarkus_Database_connection](https://github.com/Rushi-Jadhav-30/Quarkus_Database_connection) — Quarkus database CRUD demo

## Author

**Rushikesh Jadhav** — Java Backend Developer (Spring Boot, Kafka, AWS), Pune, India.
GitHub: [@Rushi-Jadhav-30](https://github.com/Rushi-Jadhav-30)
