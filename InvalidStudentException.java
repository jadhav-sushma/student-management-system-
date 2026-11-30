package com.sushma.sms;

/** Thrown when student data is invalid or a duplicate is added. */
public class InvalidStudentException extends RuntimeException {
    public InvalidStudentException(String message) {
        super(message);
    }
}
