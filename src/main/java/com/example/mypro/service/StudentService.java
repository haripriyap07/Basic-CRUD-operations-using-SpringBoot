package com.example.mypro.service;

import com.example.mypro.model.Student;
import com.example.mypro.repository.StudentRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class StudentService {

    private final StudentRepository studentRepository;

    public StudentService(StudentRepository studentRepository) {
        this.studentRepository = studentRepository;
    }

    // GET ALL
    public List<Student> getAllStudents() {
        return studentRepository.findAll();
    }

    // GET BY ID
    public Student getStudentById(String id) {
        return studentRepository.findById(id).orElse(null);
    }

    // CREATE
    public Student createStudent(Student student) {
        validateStudent(student);
        return studentRepository.save(student);
    }

    // UPDATE
    public Student updateStudent(String id, Student updatedStudent) {
        validateStudent(updatedStudent);

        return studentRepository.findById(id)
                .map(student -> {
                    student.setName(updatedStudent.getName());
                    student.setAge(updatedStudent.getAge());
                    return studentRepository.save(student);
                })
                .orElse(null);
    }

    // DELETE
    public void deleteStudent(String id) {
        studentRepository.deleteById(id);
    }

    // Manual validation method
    private void validateStudent(Student student) {
        if (student.getName() == null || student.getName().trim().isEmpty()) {
            throw new IllegalArgumentException("Name cannot be empty");
        }

        if (student.getAge() == null || student.getAge() <= 0) {
            throw new IllegalArgumentException("Age must be positive");
        }
    }
}
