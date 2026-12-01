package com.example.studentmanagement.controller;




import com.example.studentmanagement.entity.Student;
import com.example.studentmanagement.service.StudentService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

    @RestController
    @RequestMapping("/students")
    public class StudentController {

        private final StudentService studentService;

        public StudentController(StudentService studentService) {
            this.studentService = studentService;
        }

        // Get all students
        @GetMapping
        public List<Student> getAllStudents() {
            return studentService.getAllStudents();
        }

        // Get student by ID
        @GetMapping("/{id}")
        public Student getStudentById(@PathVariable Long id) {
            return studentService.getStudentById(id);
        }

        // Add student
        @PostMapping
        public Student addStudent(@RequestBody Student student) {
            return studentService.saveStudent(student);
        }

        // Update student
        @PutMapping("/{id}")
        public Student updateStudent(@PathVariable Long id,
                                     @RequestBody Student student) {
            return studentService.updateStudent(id, student);
        }

        // Delete student
        @DeleteMapping("/{id}")
        public String deleteStudent(@PathVariable Long id) {
            studentService.deleteStudent(id);
            return "Student deleted successfully!";
        }
    }

