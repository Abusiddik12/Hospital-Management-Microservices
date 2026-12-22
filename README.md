# 🏥 Hospital Management Microservices Platform

A microservices-based Hospital Management System built using Java, Spring Boot, Spring Data JPA, Hibernate, and Spring Cloud OpenFeign. The application manages doctor details, patient information, and hospital appointments through three independent microservices.

## 🚀 Features

- **Doctor Details Service**: Manage doctor information, including name, salary, and specialization.
- **Patient Details Service**: Manage patient information, including name, age, phone number, gender, and assigned doctor.
- **Appointment Details Service**: Create and manage appointments using patient and doctor information.
- **Microservices Architecture**: Each service is an independent Spring Boot application with its own database.
- **Service Communication**: Spring Cloud OpenFeign for REST API communication between services.
- **DTO Pattern**: Separate request and response DTOs for data transfer.
- **Builder Pattern**: Lombok `@Builder` and custom builder classes for object construction.
- **RESTful APIs**: CRUD operations using Spring REST controllers.
- **Database Integration**: Spring Data JPA and Hibernate for persistence.

## 🛠️ Tech Stack

- **Java 17**
- **Spring Boot**
- **Spring Web**
- **Spring Data JPA**
- **Hibernate ORM**
- **Spring Cloud OpenFeign**
- **Lombok**
- **Maven**
- **Jakarta Persistence API**
- **JSON**
- **Relational Database-MySQL**
- **Postman** – API testing
- **Spring Tools for Eclipse** – Development IDE

## 📦 Prerequisites

- Java 17 or later
- Maven
- A supported relational database
- Spring Tools for Eclipse, Eclipse, or IntelliJ IDEA
- Postman
- Git
- MySQL

## 🚀 Quick Start

1. **Clone the repository**

   ```bash
   git clone <https://github.com/Abusiddik12/Hospital-Management-Microservices.git>
   cd Hospital-Management-Microservices
   ```

2. **Configure database connections**

   Update the `application.properties` file in each microservice with its database URL, username, and password. Do not commit credentials or secrets to GitHub.

   Example:

   ```properties
   spring.datasource.url=${DB_URL}
   spring.datasource.username=${DB_USERNAME}
   spring.datasource.password=${DB_PASSWORD}
   ```

3. **Build each microservice**

   Open a terminal in each service directory and run:

   ```bash
   mvn clean install
   ```

4. **Start the services**

   Start the services in this order:

   - Doctor Details Service
   - Patient Details Service
   - Appointment Details Service

   Ensure the dependent services are running before testing operations that use Feign Client.

5. **Test the APIs**

   Use Postman to test CRUD operations and inter-service communication.

## 🌐 Access Services

| **Service** | **URL** | **Port** |
|---|---|---:|
| Patient Service | [http://localhost:8091](http://localhost:8091) | 8091 |
| Doctor Service | [http://localhost:8092](http://localhost:8092) | 8092 |
| Appointment Details Service | [http://localhost:8093](http://localhost:8093) | 8093 |

> Confirm that these ports match the `server.port` values in the three `application.properties` files.

## 🗄️ Database Entities

Each microservice owns its database. The fields below are based on the entity classes shared for this project.

### 👨‍⚕️ Doctor Entity

| **Field** | **Java Data Type** | **Description** |
|---|---|---|
| `doctorId` | `int` | Doctor primary ID |
| `doctorName` | `String` | Doctor name |
| `salary` | `Long` | Doctor salary |
| `specialistCategory` | `String` | Doctor specialization |

### 🧑 Patient Entity

| **Field** | **Java Data Type** | **Description** |
|---|---|---|
| `patientId` | `int` | Patient primary ID |
| `patientName` | `String` | Patient name |
| `age` | `int` | Patient age |
| `phoneNum` | `long` | Patient phone number |
| `gender` | `String` | Patient gender |
| `doctorId` | `int` | Associated doctor ID |

**Constraint:** `phoneNum` is configured with `@Column(unique = true)`.

### 📅 Appointment Entity

| **Field** | **Java Data Type** | **Description** |
|---|---|---|
| `appointmentId` | `int` | Appointment primary ID |
| `patientId` | `int` | Associated patient ID |
| `doctorId` | `int` | Associated doctor ID |
| `patientName` | `String` | Patient name |
| `doctorName` | `String` | Doctor name |
| `appointmentDate` | `LocalDate` | Appointment date |
| `appointmentTime` | `LocalTime` | Appointment time |
| `status` | `String` | Appointment status |

The patient, doctor, and appointment identifiers are stored as regular fields in the entity classes shown; they are not shown as direct JPA entity relationships.

## 🔄 Service Communication

Communication between microservices is implemented using synchronous REST APIs through Spring Cloud OpenFeign.

- **Patient Service → Doctor Service**: Uses `DoctorFeignClient` to retrieve doctor information by doctor ID.
- **Appointment Service → Patient Service**: Uses `PatientFeignClient` to retrieve patient information by patient ID.
- **Appointment Service → Doctor Service**: Uses `DoctorFeignClient` to retrieve doctor information by doctor ID.

### Patient–Doctor Flow

1. Patient Service retrieves a patient record from its database.
2. It reads the associated `doctorId`.
3. `DoctorFeignClient` calls the Doctor Service REST API.
4. Doctor Service retrieves the doctor information from its own database.
5. Doctor Service returns the information through a response DTO.
6. Patient Service uses the response to build the patient response, including doctor information.

### Appointment Flow

1. The client sends an appointment request containing patient and doctor identifiers, date, and time.
2. Appointment Service calls Patient Service through `PatientFeignClient`.
3. Appointment Service calls Doctor Service through `DoctorFeignClient`.
4. The service uses the returned information to populate appointment details.
5. Appointment Service persists the appointment in its own database.

## 🧩 Project Structure

```text
Hospital-Management-Microservices/
│
├── hospital-doctordetails/
│   └── src/main/java/com/hospital/doctor/
│       ├── builder/
│       │   └── DoctorBuilder.java
│       ├── controller/
│       │   └── DoctorController.java
│       ├── dao/
│       │   └── DoctorRepository.java
│       ├── dtorequest/
│       │   └── DoctorCreateRequestDTO.java
│       ├── dtoresponse/
│       │   └── DoctorResponse.java
│       ├── entity/
│       │   └── Doctor.java
│       ├── service/
│       │   └── DoctorService.java
│       └── HospitalDoctordetailsApplication.java
│
├── hospital-patientdetails/
│   └── src/main/java/com/hospital/patient/
│       ├── builder/
│       │   └── PatientBuilder.java
│       ├── controller/
│       │   └── PatientController.java
│       ├── dao/
│       │   └── PatientRepo.java
│       ├── dtorequest/
│       │   └── PatientCreateRequestDTO.java
│       ├── dtoresponse/
│       │   ├── DoctorResponse.java
│       │   └── PatientResponse.java
│       ├── entity/
│       │   └── Patient.java
│       ├── feign/
│       │   └── DoctorFeignClient.java
│       ├── service/
│       │   └── PatientService.java
│       └── HospitalPatientdetailsApplication.java
│
├── hospital-appointmentdetails/
│   └── src/main/java/com/hospital/appointmentdetails/
│       ├── builder/
│       │   └── AppointmentBuilder.java
│       ├── controller/
│       │   └── AppointmentController.java
│       ├── dao/
│       │   └── AppointmentDetailsRepo.java
│       ├── dtorequest/
│       │   └── AppointmentCreateDTORequest.java
│       ├── dtoresponse/
│       │   ├── Appointmentresponse.java
│       │   ├── DoctorResponse.java
│       │   └── PatientResponse.java
│       ├── entity/
│       │   └── AppointmentDetails.java
│       ├── feignclient/
│       │   ├── DoctorFeignClient.java
│       │   └── PatientFeignClient.java
│       ├── service/
│       │   └── AppointmentService.java
│       └── HospitalAppointmentdetailsApplication.java
│
├── .gitignore
└── README.md
```

> This structure reflects the package and class names visible in the project screenshots. Add or remove entries to match the final repository contents.

## 🧪 Running Tests

To execute tests for an individual microservice, open a terminal in that service's directory and run:

```bash
mvn test
```

To build an individual service:

```bash
mvn clean install
```

## 🔑 Important Concepts Implemented

- Spring Boot dependency injection
- REST API development and CRUD operations
- Spring Data JPA and Hibernate ORM
- Entity and DTO mapping
- Lombok annotations
- Builder pattern
- Spring Cloud OpenFeign
- Inter-service REST communication
- Database-per-Service architecture
- Java `LocalDate` and `LocalTime`

## 🔮 Future Enhancements

- Swagger/OpenAPI documentation
- Netflix Eureka service discovery
- Spring Cloud LoadBalancer
- Resilience4j Circuit Breaker
- Spring Security and JWT authentication
- Centralized configuration
- Docker containerization
- Unit and integration testing
- CI/CD using Jenkins or GitHub Actions

## 🤝 Contributing

1. Fork the repository.
2. Create a feature branch: `git checkout -b feature/NewFeature`.
3. Commit your changes: `git commit -m "Add NewFeature"`.
4. Push to the branch: `git push origin feature/NewFeature`.
5. Open a Pull Request.

## 👨‍💻 Author

**Your Name**  
Java Backend Developer | Spring Boot | Microservices

## 🙏 Acknowledgments

- Built with ❤️ using Java and Spring Boot.
- Inspired by real-world hospital management workflows.
- Developed to gain practical experience in backend development and microservices communication.
