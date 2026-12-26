package com.training.student;

import java.util.Scanner;

import org.springframework.context.annotation.AnnotationConfigApplicationContext;

import com.training.student.config.AppConfig;
import com.training.student.model.Student;
import com.training.student.service.StudentService;

public class Main {
    private static final Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        try (AnnotationConfigApplicationContext context =
                new AnnotationConfigApplicationContext(AppConfig.class)) {

            StudentService service = context.getBean(StudentService.class);

            while (true) {
                System.out.println("\n1.Add \n2.List \n3.Search \n4.Update \n5.Delete \n0.Exit");
                String choice = ask("Enter your Choice");
                if (choice.equals("0")) break;

                try {
                    switch (choice) {
                        case "1":
                            service.registerStudent(readStudent());
                            System.out.println("Student added.");
                            break;
                        case "2":
                            service.listStudents().forEach(System.out::println);
                            break;
                        case "3":
                            System.out.println(service.findStudent(askNumber("ID")));
                            break;
                        case "4":
                            service.updateStudent(readStudent());
                            System.out.println("Student updated.");
                            break;
                        case "5":
                            service.deleteStudent(askNumber("ID"));
                            System.out.println("Student deleted.");
                            break;
                       
                        default:
                            System.out.println("Invalid choice.");
                    }
                } catch (NumberFormatException e) {
                    System.out.println("Error: ID and age must be whole numbers.");
                } catch (IllegalArgumentException e) {
                    System.out.println("Error: " + e.getMessage());
                }
            }
        }
    }

    private static String ask(String label) {
        System.out.print(label + ": ");
        return sc.nextLine().trim();
    }

    private static int askNumber(String label) {
        return Integer.parseInt(ask(label));
    }

    private static Student readStudent() {
        return new Student(askNumber("ID"), ask("Full name"), ask("Email"),
                ask("Course"), askNumber("Age"));
    }
}