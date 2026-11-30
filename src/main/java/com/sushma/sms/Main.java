package com.sushma.sms;

import java.util.Scanner;

/** Simple console menu for the Student Management System. */
public class Main {
    public static void main(String[] args) {
        StudentService service = new StudentService(new StudentRepository());
        Scanner in = new Scanner(System.in);
        boolean running = true;
        while (running) {
            System.out.println("\n1.Add 2.View 3.Update marks 4.Delete 5.List all 6.Average 7.Topper 0.Exit");
            System.out.print("Choice: ");
            String choice = in.nextLine().trim();
            try {
                switch (choice) {
                    case "1" -> {
                        System.out.print("Id: ");
                        int id = Integer.parseInt(in.nextLine().trim());
                        System.out.print("Name: ");
                        String name = in.nextLine();
                        System.out.print("Marks: ");
                        double marks = Double.parseDouble(in.nextLine().trim());
                        service.addStudent(id, name, marks);
                        System.out.println("Added.");
                    }
                    case "2" -> {
                        System.out.print("Id: ");
                        System.out.println(service.getStudent(Integer.parseInt(in.nextLine().trim())));
                    }
                    case "3" -> {
                        System.out.print("Id: ");
                        int id = Integer.parseInt(in.nextLine().trim());
                        System.out.print("New marks: ");
                        service.updateMarks(id, Double.parseDouble(in.nextLine().trim()));
                        System.out.println("Updated.");
                    }
                    case "4" -> {
                        System.out.print("Id: ");
                        service.deleteStudent(Integer.parseInt(in.nextLine().trim()));
                        System.out.println("Deleted.");
                    }
                    case "5" -> service.listStudents().forEach(System.out::println);
                    case "6" -> System.out.printf("Average: %.2f%n", service.averageMarks());
                    case "7" -> System.out.println(service.topper().map(Student::toString).orElse("No students"));
                    case "0" -> running = false;
                    default -> System.out.println("Invalid choice.");
                }
            } catch (NumberFormatException e) {
                System.out.println("Please enter a valid number.");
            } catch (InvalidStudentException | StudentNotFoundException e) {
                System.out.println("Error: " + e.getMessage());
            }
        }
    }
}
