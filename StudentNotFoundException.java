package com.sushma.sms;

/** Thrown when a student with the given id does not exist. */
public class StudentNotFoundException extends RuntimeException {
    public StudentNotFoundException(int id) {
        super("Student not found with id: " + id);
    }
}
