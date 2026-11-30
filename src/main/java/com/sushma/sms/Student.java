package com.sushma.sms;

/** A student with an id, name and marks (0 to 100). */
public class Student {
    private final int id;
    private String name;
    private double marks;

    public Student(int id, String name, double marks) {
        if (id <= 0) {
            throw new InvalidStudentException("Id must be positive");
        }
        validateName(name);
        validateMarks(marks);
        this.id = id;
        this.name = name.trim();
        this.marks = marks;
    }

    private static void validateName(String name) {
        if (name == null || name.isBlank()) {
            throw new InvalidStudentException("Name must not be empty");
        }
    }

    private static void validateMarks(double marks) {
        if (marks < 0 || marks > 100) {
            throw new InvalidStudentException("Marks must be between 0 and 100");
        }
    }

    public int getId() { return id; }
    public String getName() { return name; }
    public double getMarks() { return marks; }

    public void setMarks(double marks) {
        validateMarks(marks);
        this.marks = marks;
    }

    @Override
    public String toString() {
        return id + " | " + name + " | " + marks;
    }
}
