package com.sushma.sms;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

/** Integration test: StudentService and StudentRepository working together. */
class StudentIntegrationTest {

    @Test
    void fullWorkflowKeepsServiceAndRepositoryConsistent() {
        StudentRepository repository = new StudentRepository();
        StudentService service = new StudentService(repository);

        service.addStudent(1, "Asha", 70);
        service.addStudent(2, "Ravi", 90);
        service.addStudent(3, "Meena", 80);
        assertEquals(3, repository.findAll().size());
        assertEquals(80.0, service.averageMarks(), 0.0001);

        service.updateMarks(1, 100);
        assertEquals("Asha", service.topper().orElseThrow().getName());
        assertEquals(100, repository.findById(1).orElseThrow().getMarks());

        service.deleteStudent(2);
        assertFalse(repository.exists(2));
        assertEquals(2, service.listStudents().size());
        assertEquals(90.0, service.averageMarks(), 0.0001);
    }

    @Test
    void failedOperationsDoNotChangeStoredData() {
        StudentRepository repository = new StudentRepository();
        StudentService service = new StudentService(repository);
        service.addStudent(1, "Asha", 70);

        assertThrows(InvalidStudentException.class, () -> service.updateMarks(1, 500));
        assertThrows(InvalidStudentException.class, () -> service.addStudent(1, "Dup", 50));

        assertEquals(70, service.getStudent(1).getMarks());
        assertEquals("Asha", service.getStudent(1).getName());
        assertEquals(1, repository.findAll().size());
    }
}
