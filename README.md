# Student Management System

An application to add, view, search, update and delete student records, built in three stages.

## Task 1: Angular Frontend (Task1_Angular)
The screens the user sees: a student form with validation, a student list with search, edit and delete, and a dashboard. Data is kept in an array, so it resets on refresh.

## Task 2: Spring Framework (Task2_maven)
A Java console application. Spring creates the objects and connects them (dependency injection). The service checks the input and the repository stores it in an ArrayList.

Flow: Main → Service → Repository → ArrayList

## Task 3: Full Stack (Task3_sp)
Angular connected to a Spring Boot REST API, with data saved permanently in PostgreSQL. The dashboard shows a students-by-course graph.

Flow: Angular → Controller → Service → Repository → PostgreSQL

## Technologies
Angular, TypeScript, Java, Spring, Spring Boot, PostgreSQL, Maven, Postman, Git
