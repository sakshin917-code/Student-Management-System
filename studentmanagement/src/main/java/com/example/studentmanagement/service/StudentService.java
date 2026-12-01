package com.example.studentmanagement.service;




import com.example.studentmanagement.entity.Student;
import com.example.studentmanagement.repository.StudentRepository;
import org.springframework.stereotype.Service;

import java.util.List;

    @Service
    public class StudentService {

        private final StudentRepository studentRepository;

        public StudentService(StudentRepository studentRepository) {
            this.studentRepository = studentRepository;
        }

        // Get all students
        public List<Student> getAllStudents() {
            return studentRepository.findAll();
        }

        // Get student by ID
        public Student getStudentById(Long id) {
            return studentRepository.findById(id).orElse(null);
        }

        // Add student
        public Student saveStudent(Student student) {
            return studentRepository.save(student);
        }

        // Update student
        public Student updateStudent(Long id, Student student) {
            student.setId(id);
            return studentRepository.save(student);
        }

        // Delete student
        public void deleteStudent(Long id) {
            studentRepository.deleteById(id);
        }
    }

