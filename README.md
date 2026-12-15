## 📸 Application Screenshots

### Dashboard
![Bug Tracking Dashboard](screenshots/Dashboard.png)

### Add New Bug
![Add Bug](screenshots/Add%20Bug.png)

### Bug Details
![Bug Details](screenshots/Bug%20Details.png)

# 🐞 Bug Tracking System

A web-based Bug Tracking System developed using **Java Spring Boot and MySQL** to help manage, monitor and track software bugs efficiently.

## 🚀 Features

- Add and register new bugs.
- View all reported bugs.
- View individual bug details.
- Edit existing bug information.
- Delete bug records.
- Dashboard displaying bug information.
- Export bug records in CSV format.

## 🛠️ Technologies Used

| Technology | Purpose |
|---|---|
| Java | Backend programming |
| Spring Boot | Web application framework |
| Spring Data JPA | Database operations |
| MySQL | Database management |
| HTML & CSS | Frontend design |
| Thymeleaf | Dynamic web pages |
| Maven | Project management |

## 📂 Project Structure

```text
BugTrackingSystem/
├── src/
│   ├── main/
│   │   ├── java/com/bugtracking/web/
│   │   │   ├── controller/
│   │   │   ├── model/
│   │   │   ├── repository/
│   │   │   ├── service/
│   │   │   └── BugtrackingWebApplication.java
│   │   └── resources/
│   │       ├── templates/
│   │       └── application.properties
│   └── test/
├── pom.xml
├── mvnw
├── mvnw.cmd
└── README.md
```

## ⚙️ How to Run

### 1. Clone the repository

```bash
git clone https://github.com/tanmay-05-p/BugTrackingSystem.git
```

### 2. Open the project

Open the project folder in Eclipse, Spring Tool Suite or another Java IDE.

### 3. Configure MySQL

Create a MySQL database:

```sql
CREATE DATABASE bug_tracker;
```

### 4. Configure database credentials

Set the following environment variables:

```text
DB_URL=jdbc:mysql://localhost:3306/bug_tracker?useSSL=false&allowPublicKeyRetrieval=true&serverTimezone=Asia/Kolkata
DB_USERNAME=your_mysql_username
DB_PASSWORD=your_mysql_password
```

Replace the values with your own MySQL credentials.

### 5. Run the application

On Windows PowerShell:

```powershell
.\mvnw.cmd spring-boot:run
```

### 6. Open