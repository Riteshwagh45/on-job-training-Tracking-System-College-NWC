# On-Job-Training (OJT) Tracking System

An enterprise-grade, robust web application built with Spring Boot to streamline, track, and manage student On-Job-Training (OJT) and internships. This system bridges the gap between students, academic mentors (teachers), and corporate environments by providing real-time tracking of attendance, company allocations, feedback loops, and automated document handling.

---

## 🚀 Key Features

### 👤 Role-Based Portals & Dashboards
*   **Admin Dashboard:** Centralized management for allocating students to companies, tracking overall progress, and configuring global settings.
*   **Teacher/Mentor Dashboard:** Monitor allocated student cohorts, evaluate daily or weekly training progression, and manage document reviews.
*   **Student Portal:** Log training details, view assigned company structures, manage training sessions, and download academic templates.

### 📅 Core Tracking Engines
*   **Attendance Tracking:** Automated framework to record, audit, and approve daily OJT attendance stamps.
*   **Session Logs:** Structural capture of student training sessions to review milestones accomplished during the internship timeline.
*   **Feedback System:** Multi-directional feedback channels allowing mentors and corporate supervisors to systematically grade student performance.

### 📄 Document & PDF Management
*   **Annexure Automation:** Dedicated service engine built to process, map, and reference standardized institutional OJT templates (`OJT_Annexures.pdf`).

---

## 🛠️ Tech Stack

*   **Backend Framework:** Java / Spring Boot 3.x
*   **Build Tool & Dependency Manager:** Maven
*   **Database Integration:** Spring Data JPA (Supports MySQL / PostgreSQL via configuration)
*   **Security Architecture:** Custom Authentication Engine (`AuthController`, `UserRepository`)
*   **Frontend Interface:** Responsive HTML5, CSS3, JavaScript integrated natively via Spring Static Resources

---

## 📁 Repository Structure

```text
On-Job-Training-Tracking-System
├── .mvn/                      # Maven wrapper components
├── src/
│   ├── main/
│   │   ├── java/com/shubham/online_job_traning/
│   │   │   ├── controller/    # REST Endpoints (Admin, Auth, Student, Teacher, PDF)
│   │   │   ├── model/         # Database Entities (User, Student, Teacher, Attendance, Session)
│   │   │   ├── repository/    # JPA Data Repositories
│   │   │   └── service/       # Core Business Logic Engines (Attendance, Student, Pdf)
│   │   └── resources/
│   │       ├── static/        # Frontend Dashboards (Login, Admin, Teacher, Student)
│   │       ├── pdfs/          # Core institutional PDF documentation templates
│   │       └── application.properties # Main system settings Configuration
└── pom.xml                    # Maven Project Object Model file
⚙️ Step-by-Step Installation & Setup Guide
Follow these sequential steps to run the complete environment locally:

Prerequisites
Java Development Kit (JDK): Version 17 or higher installed.

Database Server: MySQL Server or equivalent relational database running.

Step 1: Database Setup
Open your database terminal or administration UI (like MySQL Workbench).

Create a new schema named ojt_tracking:

SQL
   CREATE DATABASE ojt_tracking;
Step 2: Configure System Properties
Navigate to src/main/resources/application.properties and customize the database connection details matching your local environment settings:

Properties
spring.datasource.url=jdbc:mysql://localhost:3006/ojt_tracking?useSSL=false&serverTimezone=UTC
spring.datasource.username=YOUR_DATABASE_USERNAME
spring.datasource.password=YOUR_DATABASE_PASSWORD

# Hibernate Configuration
spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true
Step 3: Run the Application
Using your IDE (IntelliJ IDEA / Eclipse):
Import the project folder into your IDE as a Maven Project.

Wait for dependencies to resolve automatically.

Open OnlineJobTraningApplication.java and click the Run button.

Using the Terminal / Command Line:
Navigate to the root directory where pom.xml resides and type:

On Windows:

Bash
    mvnw.cmd spring-boot:run
    ```
*   **On Linux / macOS:**
```bash
    chmod +x mvnw
    ./mvnw spring-boot:run
    ```

### Step 4: Accessing the Application
Once the terminal logs confirm the embedded Tomcat server has fully started, open your web browser and route to:
```text
http://localhost:8080/login.html
🛡️ License
Distributed under the MIT License. See LICENSE for more details.


***

### 💡 Tips for Making it Pop:
1. **Create a `LICENSE` file:** GitHub loves projects with open-source licenses. Add a file named `LICENSE` in your project root with standard MIT license text.
2. **Add Screenshots:** Once you push this code to your repository `on-job-training-Tracking
