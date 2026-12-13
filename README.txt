RESTAURANT MENU MANAGEMENT SYSTEM

Folder structure:
- frontend/: index.html, style.css, script.js
- backend/: Spring Boot Maven project

RUN BACKEND FIRST
1. Install Java 17+ and MySQL.
2. Open backend/src/main/resources/application.properties.
3. Replace YOUR_MYSQL_PASSWORD with your local MySQL password.
4. Create database restaurant_db in MySQL if needed.
5. Open a terminal in the backend folder and run:
   mvn spring-boot:run
   On Windows with Maven Wrapper (if present): .\mvnw.cmd spring-boot:run

RUN FRONTEND
1. Keep the backend running at http://localhost:8080.
2. Open frontend/index.html in a browser, preferably using VS Code Live Server.
3. Register a user, then log in.
4. Use Manage Menu to add menu items before booking.

API note:
The frontend calls the Spring Boot API at http://localhost:8080/api.
The included backend login validates credentials but does not issue JWT tokens or protect endpoints with authenticated sessions. This is a development project, not production-ready authentication.
