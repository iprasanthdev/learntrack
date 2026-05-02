package com.airtribe.learntrack.repository;

import com.airtribe.learntrack.entity.Student;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Optional;

public class StudentRepository {
    private final List<Student> students = new ArrayList<>();

    public void save(Student student) {
        if (findById(student.getId()).isPresent()) {
            throw new IllegalArgumentException("Student with ID " + student.getId() + " already exists.");
        }
        students.add(student);
    }

    public List<Student> findAll() {
        return Collections.unmodifiableList(students);
    }

    public Optional<Student> findById(Integer id) {
        return students.stream()
                .filter(s -> s.getId().equals(id))
                .findFirst();
    }
}
