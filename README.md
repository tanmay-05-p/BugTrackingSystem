\# 🐞 Bug Tracking System



A web-based Bug Tracking System developed using Java Spring Boot and MySQL to help manage, monitor and track software bugs efficiently.



\## 🚀 Features



\- Add and register new bugs.

\- View all reported bugs.

\- View individual bug details.

\- Edit existing bug information.

\- Delete bug records.

\- Dashboard displaying bug information.

\- Export bug records in CSV format.



\## 🛠️ Technologies Used



| Technology | Purpose |

|---|---|

| Java | Backend programming |

| Spring Boot | Web application framework |

| Spring Data JPA | Database operations |

| MySQL | Database management |

| HTML \& CSS | Frontend design |

| Thymeleaf | Dynamic web pages |

| Maven | Project management |



\## 📂 Project Structure



```text

bugtracking-web/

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

└── README.md

```



\## ⚙️ How to Run



\### 1. Clone the repository



```bash

git clone https://github.com/tanmay-05-p/BugTrackingSystem.git

```



\### 2. Open the project



Open the project folder in Eclipse, Spring Tool Suite or another Java IDE.



\### 3. Configure MySQL



Create a MySQL database:



```sql

CREATE DATABASE bug\_tracker;

```



Configure these environment variables before running the application:



```text

DB\_URL=jdbc:mysql://localhost:3306/bug\_tracker?useSSL=false\&allowPublicKeyRetrieval=true\&serverTimezone=Asia/Kolkata

DB\_USERNAME=your\_mysql\_username

DB\_PASSWORD=your\_mysql\_password

```



\### 4. Run the application



On Windows PowerShell:



```powershell

.\\mvnw.cmd spring-boot:run

```



\### 5. Open in browser



```text

http://localhost:8081

```



\## 🎯 Project Objective



The main objective of this project is to simplify software bug management by providing a centralized platform to create, update, view and monitor reported bugs.



\## 👨‍💻 Developer



\*\*Tanmay Pansare\*\*



\- GitHub: \[tanmay-05-p](https://github.com/tanmay-05-p)

\- LinkedIn: \[Connect with me](https://linkedin.com/in/tanmay-pansare-baa904378/)



\---



⭐ If you find this project interesting, feel free to explore the repository!

