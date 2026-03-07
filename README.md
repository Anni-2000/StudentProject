![Alt text for your image](demo1.png)
![Alt text for your image](demo2.png)
![Alt text for your image](demo3.png)
![Alt text for your image](Home.png)
![Alt text for your image](demo4.png)

 Thymeleaf Spring Healthcare Project

A comprehensive healthcare management web application built with Spring Boot and Thymeleaf. This project demonstrates a modern approach to managing patient records, appointments, and medical staff workflows in a clinic or hospital environment.

## Features

- **Patient Management** – Register, update, view, and search patient profiles.
- **Appointment Scheduling** – Book, reschedule, and cancel appointments with doctors.
- **Doctor Management** – Maintain doctor profiles, specialties, and availability.
- **Medical Records** – Store and retrieve patient visit histories and diagnoses.
- **User Authentication & Authorization** – Role-based access (Admin, Doctor, Receptionist).
- **Responsive UI** – Built with Thymeleaf and Bootstrap for a clean, mobile-friendly interface.
- **REST API Endpoints** – Expose selected services for integration with external systems.
- **Database Integration** – Uses Spring Data JPA with MySQL/PostgreSQL.

## Technologies Used

- **Backend:** Java 17, Spring Boot 3.x, Spring MVC, Spring Security, Spring Data JPA
- **Frontend:** Thymeleaf, HTML5, CSS3, Bootstrap 5, JavaScript
- **Database:** MySQL / PostgreSQL (configurable)
- **Build Tool:** Maven
- **Other:** Lombok, ModelMapper, Validation API, Hibernate

## Prerequisites

- Java Development Kit (JDK) 17 or later
- Apache Maven 3.6+
- MySQL or PostgreSQL server
- Git (optional, for cloning)

## Setup and Installation

1. **Clone the repository**
   ```bash
   git clone https://github.com/yourusername/thymeleaf-spring-healthcare.git
   cd thymeleaf-spring-healthcare
Configure the database

Create a database (e.g., healthcare_db)

Update src/main/resources/application.properties with your database credentials:

properties
spring.datasource.url=jdbc:mysql://localhost:3306/healthcare_db
spring.datasource.username=root
spring.datasource.password=yourpassword
spring.jpa.hibernate.ddl-auto=update
Build the project

bash
mvn clean install
Run the application

bash
mvn spring-boot:run
The application will start on http://localhost:8080.

Access the application

Default admin credentials (if seeded): admin / admin123 (you can change this in the data loader).

Usage
Admin Dashboard – Manage users, view system logs, configure settings.

Doctor View – View appointments, update availability, add diagnoses.

Receptionist View – Register patients, schedule appointments.

Public pages (login, registration) are accessible without authentication.

Project Structure
text
src/
├── main/
│   ├── java/com/example/healthcare/
│   │   ├── controller/          # Thymeleaf controllers
│   │   ├── model/                # Entity classes
│   │   ├── repository/           # Spring Data JPA repositories
│   │   ├── service/              # Business logic layer
│   │   ├── config/               # Security and configuration classes
│   │   └── HealthcareApplication.java
│   └── resources/
│       ├── templates/             # Thymeleaf HTML templates
│       ├── static/                 # CSS, JS, images
│       └── application.properties
└── test/                          # Unit and integration tests
Contributing
Contributions are welcome! Please fork the repository and submit a pull request with your improvements. Ensure code follows standard Java conventions and includes appropriate tests.
