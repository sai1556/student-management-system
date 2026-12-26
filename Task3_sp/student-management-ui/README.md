# Task 3: Spring Boot, PostgreSQL and Angular

## Folders
- student-management-boot: Spring Boot REST API
- student-management-ui: Angular frontend

## Features
- Add, view, search, edit and delete students
- Data saved in PostgreSQL
- Dashboard with a students-by-course graph

## REST APIs
- GET /api/students
- GET /api/students/{id}
- POST /api/students
- PUT /api/students/{id}
- DELETE /api/students/{id}

## How to Run
1. Create a database named student_management.
2. Set the DB_PASSWORD environment variable.
3. Run StudentManagementBootApplication.
4. In student-management-ui, run npm install and then ng serve.
5. Open http://localhost:4200
