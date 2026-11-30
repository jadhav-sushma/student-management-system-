package com.sushma.sms;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

/** Unit tests for StudentService. */
class StudentServiceTest {
    private StudentService service;

    @BeforeEach
    void setUp() {
        service = new StudentService(new StudentRepository());
    }

    @Test
    void addAndGetStudent() {
        service.addStudent(1, "Asha", 80);
        assertEquals("Asha", service.getStudent(1).getName());
    }

    @Test
    void duplicateIdIsRejected() {
        service.addStudent(1, "Asha", 80);
        assertThrows(InvalidStudentException.class, () -> service.addStudent(1, "Ravi", 70));
    }

    @Test
    void invalidDataIsNotStored() {
        assertThrows(InvalidStudentException.class, () -> service.addStudent(1, "", 80));
        assertTrue(service.listStudents().isEmpty());
    }

    @Test
    void getMissingStudentThrows() {
        assertThrows(StudentNotFoundException.class, () -> service.getStudent(99));
    }

    @Test
    void updateMarksChangesValue() {
        service.addStudent(1, "Asha", 80);
        service.updateMarks(1, 95);
        assertEquals(95, service.getStudent(1).getMarks());
    }

    @Test
    void updateMissingStudentThrows() {
        assertThrows(StudentNotFoundException.class, () -> service.updateMarks(5, 60));
    }

    @Test
    void deleteRemovesStudent() {
        service.addStudent(1, "Asha", 80);
        service.deleteStudent(1);
        assertThrows(StudentNotFoundException.class, () -> service.getStudent(1));
    }

    @Test
    void deleteMissingStudentThrows() {
        assertThrows(StudentNotFoundException.class, () -> service.deleteStudent(1));
    }

    @Test
    void averageOfEmptyListIsZero() {
        assertEquals(0.0, service.averageMarks());
    }

    @Test
    void averageIsCalculatedCorrectly() {
        service.addStudent(1, "A", 60);
        service.addStudent(2, "B", 80);
        assertEquals(70.0, service.averageMarks(), 0.0001);
    }

    @Test
    void topperIsHighestMarks() {
        service.addStudent(1, "A", 60);
        service.addStudent(2, "B", 90);
        service.addStudent(3, "C", 75);
        assertEquals("B", service.topper().orElseThrow().getName());
    }

    @Test
    void topperIsEmptyWhenNoStudents() {
        assertTrue(service.topper().isEmpty());
    }
}
