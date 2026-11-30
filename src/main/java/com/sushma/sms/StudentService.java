package com.sushma.sms;

import java.util.Comparator;
import java.util.List;
import java.util.Optional;

/** Business logic for managing students. */
public class StudentService {
    private final StudentRepository repository;

    public StudentService(StudentRepository repository) {
        this.repository = repository;
    }

    public void addStudent(int id, String name, double marks) {
        if (repository.exists(id)) {
            throw new InvalidStudentException("Student already exists with id: " + id);
        }
        repository.save(new Student(id, name, marks));
    }

    public Student getStudent(int id) {
        return repository.findById(id).orElseThrow(() -> new StudentNotFoundException(id));
    }

    public void updateMarks(int id, double marks) {
        getStudent(id).setMarks(marks);
    }

    public void deleteStudent(int id) {
        if (!repository.deleteById(id)) {
            throw new StudentNotFoundException(id);
        }
    }

    public List<Student> listStudents() {
        return repository.findAll();
    }

    public double averageMarks() {
        return repository.findAll().stream()
                .mapToDouble(Student::getMarks)
                .average()
                .orElse(0.0);
    }

    public Optional<Student> topper() {
        return repository.findAll().stream()
                .max(Comparator.comparingDouble(Student::getMarks));
    }
}
