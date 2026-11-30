package com.sushma.sms;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

/** In-memory storage for students. */
public class StudentRepository {
    private final Map<Integer, Student> store = new LinkedHashMap<>();

    public void save(Student student) {
        store.put(student.getId(), student);
    }

    public Optional<Student> findById(int id) {
        return Optional.ofNullable(store.get(id));
    }

    public List<Student> findAll() {
        return new ArrayList<>(store.values());
    }

    public boolean deleteById(int id) {
        return store.remove(id) != null;
    }

    public boolean exists(int id) {
        return store.containsKey(id);
    }
}
