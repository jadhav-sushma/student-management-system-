package com.sushma.sms;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

/** Unit tests for the Student class (including edge cases). */
class StudentTest {

    @Test
    void createsValidStudent() {
        Student s = new Student(1, "  Asha  ", 85.5);
        assertEquals(1, s.getId());
        assertEquals("Asha", s.getName());
        assertEquals(85.5, s.getMarks());
    }

    @Test
    void acceptsBoundaryMarks() {
        assertEquals(0, new Student(1, "A", 0).getMarks());
        assertEquals(100, new Student(2, "B", 100).getMarks());
    }

    @Test
    void rejectsNullName() {
        assertThrows(InvalidStudentException.class, () -> new Student(1, null, 50));
    }

    @Test
    void rejectsBlankName() {
        assertThrows(InvalidStudentException.class, () -> new Student(1, "   ", 50));
    }

    @Test
    void rejectsZeroOrNegativeId() {
        assertThrows(InvalidStudentException.class, () -> new Student(0, "A", 50));
        assertThrows(InvalidStudentException.class, () -> new Student(-5, "A", 50));
    }

    @Test
    void rejectsMarksOutOfRange() {
        assertThrows(InvalidStudentException.class, () -> new Student(1, "A", -0.1));
        assertThrows(InvalidStudentException.class, () -> new Student(1, "A", 100.1));
    }

    @Test
    void setMarksValidatesRange() {
        Student s = new Student(1, "A", 50);
        s.setMarks(90);
        assertEquals(90, s.getMarks());
        assertThrows(InvalidStudentException.class, () -> s.setMarks(150));
        assertEquals(90, s.getMarks());
    }
}
