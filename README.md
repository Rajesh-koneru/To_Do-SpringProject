#  ToDo Spring Boot Application

A backend Todo Management Application built using **Java Spring Boot** and **MySQL** that allows users to create, manage, update, and delete daily tasks efficiently through RESTful APIs.

---

#  Features

- Create new tasks
- View all tasks
- Update task details
- Delete tasks
- Mark tasks as completed
- RESTful API architecture
- MySQL database integration
- Layered backend architecture
- Exception handling and validation
- API testing using Postman

---

#  Tech Stack

| Technology | Usage |
|------------|-------|
| Java | Core Programming Language |
| Spring Boot | Backend Framework |
| Spring Data JPA | Database Operations |
| MySQL | Database |
| Maven | Dependency Management |
| REST APIs | API Communication |
| Postman | API Testing |
| Git & GitHub | Version Control |

---

#  Project Structure

```bash
src
 ┣ main
 ┃ ┣ java
 ┃ ┃ ┗ com.example.todo
 ┃ ┃ ┣ controller
 ┃ ┃ ┣ service
 ┃ ┃ ┣ repository
 ┃ ┃ ┣ model
 ┃ ┃ ┗ exception
 ┃ ┗ resources
 ┃ ┃ ┣ application.properties
 ┗ test
```
# Setup Instructions

1️ Clone the Repository
```
git clone https://github.com/Rajesh-koneru/To_Do-SpringProject.git
```
2️ Navigate to Project Directory

```cd To_Do-SpringProject```

3️ Configure MySQL Database

   ```
Create a MySQL database:

    CREATE DATABASE todo_db;

    Update application.properties file:

    spring.datasource.url=jdbc:mysql://localhost:3306/todo_db
    spring.datasource.username=your_username
    spring.datasource.password=your_password
    
    spring.jpa.hibernate.ddl-auto=update
    spring.jpa.show-sql=true
 ```
4️ Run the Application
```
Using Maven:

mvn spring-boot:run

OR

Run directly from your IDE.

 Application Running
```
Once started successfully:
```
Tomcat started on port(s): 8080

API Base URL:

http://localhost:8080
```
