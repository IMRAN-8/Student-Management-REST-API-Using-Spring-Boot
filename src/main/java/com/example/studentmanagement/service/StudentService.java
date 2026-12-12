package com.example.studentmanagement.service;

import com.example.studentmanagement.model.Student;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

@Service
public class StudentService {

    // The assignment allows an in-memory HashMap instead of a database.
    private final Map<Long, Student> students = new HashMap<>();

    public boolean addStudent(Student student) {
        if (students.containsKey(student.getId())) {
            return false;
        }
        students.put(student.getId(), student);
        return true;
    }

    public List<Student> getAllStudents() {
        return new ArrayList<>(students.values());
    }

    public Optional<Student> getStudentById(Long id) {
        return Optional.ofNullable(students.get(id));
    }

    public Optional<Student> updateStudent(Long id, Student updatedStudent) {
        if (!students.containsKey(id)) {
            return Optional.empty();
        }

        // The URL ID is used as the student's ID, even if the JSON has another ID.
        updatedStudent.setId(id);
        students.put(id, updatedStudent);
        return Optional.of(updatedStudent);
    }

    public boolean deleteStudent(Long id) {
        return students.remove(id) != null;
    }
}
