Using IntelliJ IDEA 2025.2.6
Open IntelliJ and choose Open then select the project folder (where pom.xml is).
IntelliJ will detect Maven project and import dependencies. Wait for the Maven sync.
Set Project SDK to JDK 24: File > Project Structure > Project SDK.
Build in IDE: Build > Build Project. The IDE will run pre/post compile tasks similar to the provided logs (e.g., javac 24.0.2 was used to compile java sources).
Run or debug via Run Configurations: create an Application or Maven run config (mvn spring-boot:run or package).



# hospital-management-Api — Build & Run Guide

## Overview
This document describes steps to build, test, and run the project using Maven and IntelliJ IDEA on macOS. The project was compiled with `javac 24.0.2` in the provided build logs.

## Prerequisites
- macOS (developer is using macOS)
- Java JDK 24 (or compatible JDK used in CI; ensure `java -version` shows `24.0.2` if you want exact parity)
- Apache Maven 3.6+ (verify with `mvn -v`)
- Git
- IntelliJ IDEA 2025.2.6 (optional, recommended)

Required files:
- `pom.xml` (project descriptor)
- `ReadMe.md` (this file)

## Clone repository
```bash
git clone <repository-url>
cd <repository-folder>
````

# Build from the command line

# Update dependencies and compile:
```bash
mvn -U clean compile
```

Run unit tests:
```bash
mvn test
```
Package the application (produces a JAR in target/):
```bash
mvn package
```
Full build (compile, test, package, verify):
```bash
mvn -U clean install
```

To skip tests during a quick package:
```bash
mvn -DskipTests package
```

If the project contains multiple modules and you need to build a specific module (for example hospital-management-Api), run:
mvn -pl hospital-management-Api -am package

# CI / Reproducible build hints
Use exact JDK in CI (set JAVA_HOME).
Use a reproducible Maven wrapper (mvnw) if included.
Lock plugin versions in pom.xml to avoid surprises.


# Troubleshooting
JDK mismatch: ensure both CLI java -version and IntelliJ Project SDK point to the same JDK (24.0.2).
Maven issues: run with debug to inspect problems:
```bash
mvn -X clean install
```

Dependency resolution issues: run mvn dependency:tree and check repository settings in ~/.m2/settings.xml.
Clean caches in IntelliJ: File > Invalidate Caches / Restart.
If compilation fails with nullability/pattern assertions, ensure annotation processors and compiler arguments in pom.xml are correct.


# Initialize a new Git repository
If starting a new project, initialize a Git repository and make the initial commit:
```bash
git init
git add .
git commit -m "initial commit"
git branch -M main
git remote add origin <your repository origin URL>
git push -u origin main
```

# Department module
This module manages hospital departments. It includes:
- Department entity with fields: id, name, description.
- DepartmentRepository interface for CRUD operations.
- DepartmentService class for business logic.
- DepartmentController class for RESTful endpoints.

payload example for creating a department:
```json
{
  "name": "Cardiology",
}
```

# medical-record module
This module handles patient medical records. It includes:
- MedicalRecord entity with fields: id, patientId, diagnosis, treatment.
- MedicalRecordRepository interface for CRUD operations.
- MedicalRecordService class for business logic.
- MedicalRecordController class for RESTful endpoints.

payload example for creating a medical record:
```json
{
  "patient_id": "ac1001e7-9b7d-167d-819b-7d696dd60002",
  "name": "Precetamole",
  "diagnosis": "Hypertension",
  "treatment": "Medication",
  "treatment_duration": "6 months",
  "diagnosis": "Hypertension",
  "dosage": "50mg daily",
  "frequency": "Once daily"
}
  ```

# Doctor 
This module manages doctor information. It includes:
- Doctor entity with fields: id, name, specialty, departmentId.
- DoctorRepository interface for CRUD operations.
- DoctorService class for business logic.
- DoctorController class for RESTful endpoints.
- payload example for creating a doctor:
```json
{
  "username": "dr.john",
    "password": "securepassword",
    "first_name": "John",
    "last_name": "Doe",
  "role": "nurse",
  "email": "dr.john@example.com",
  "phone_number": "123-456-7890",
  "address": "123 Main St, Cityville",
  "specialization": "Cardiology",
  "department_id": "dpt1001e7-9b7d-167d-819b-7d696dd60002"
}
```

# Patient module
This module manages patient information. It includes:
- Patient entity with fields: id, name, dateOfBirth, contactInfo.
- PatientRepository interface for CRUD operations.
- PatientService class for business logic.
- PatientController class for RESTful endpoints.
payload example for creating a patient:
```json
{
  "username": "jane.doe",
  "first_name": "Jane",
  "last_name": "Doe",
  "role": "patient",
  "email": "jane.doe@example.com",
  "diagnosis": "Diabetes",
  "phone_number": "123-456-7890",
  "address": "123 Main St, Cityville",
  "date_of_birth": "1990-01-01",
  "doctor_id": "doc1001e7-9b7d-167d-819b-7d696dd60002"
  
}
```

# Database Configuration
The application uses a relational database to store hospital management data. Configure the database connection in the `
application.properties` or `application.yml` file located in the `src/main/resources` directory.
spring.datasource.url=jdbc:postgresql://localhost:5432/db_hospital_management
spring.datasource.username=postgres
spring.datasource.password=yourpassword  
spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true
spring.jpa.properties.hibernate.dialect=org.hibernate.dialect.PostgreSQLDialect


# Running the Application
# if you have Docker installed you can run the application using docker compose
```bash
docker-compose up --build
```

Alternatively, you can run the application using Maven:
```bash
mvn spring-boot:run
```

# Note: if you don't have docker installed make sure you have postgresql installed and running on your machine.
# You can download it from https://www.postgresql.org/download/macosx/ and follow the installation instructions.
# establish a database named `db_hospital_management` 
# and update the username and password in the application.properties file accordingly.

# Accessing the Application
Once the application is running, you can access the RESTful API endpoints using a tool like Postman
or curl. The base URL for the API is:
http://localhost:8080/api

# swagger-ui.html
You can access the Swagger UI for API documentation and testing at:
http://localhost:8080/swagger-ui.html

# swagger.json
The Swagger JSON specification is available at:
http://localhost:8080/v2/api-docs
# this helps to copy the api documentation to other tools that support swagger 
# like postman for easier testing of the api endpoints.

# Conclusion
This guide provides the necessary steps to build, test, and run the hospital-management-Api project
using Maven and IntelliJ IDEA on macOS. Follow the instructions carefully to set up your development
environment and get the application running smoothly.