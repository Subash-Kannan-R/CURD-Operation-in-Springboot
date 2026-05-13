package com.example.demo.controller;

import com.example.demo.model.Student;
import com.example.demo.services.StudentService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class StudentController {

    @Autowired
    private StudentService studentService;

    // GET ALL STUDENTS
    @GetMapping("/student")
    public List<Student> getStudents() {
        return studentService.getStudents();
    }

    // GET STUDENT BY ID
    @GetMapping("/student/{id}")
    public Student getStudentById(@PathVariable int id) {
        return studentService.getStudentById(id);
    }

    // ADD STUDENT
    @PostMapping("/student/add")
    public Student addStudent(@RequestBody Student student) {
        return studentService.addStudent(student);
    }

    // UPDATE STUDENT
    @PutMapping("/student/update/{id}")
    public Student updateStudent(@PathVariable int id, @RequestBody Student student) {
        System.out.println("PUT request received for student ID: " + id + ", with data: " + student);
        return studentService.updateStudent(id, student);
    }

    // DELETE STUDENT
    @DeleteMapping("/student/delete/{id}")
    public String deleteStudent(@PathVariable int id) {
        System.out.println("DELETE request received for student ID: " + id);
        return studentService.deleteStudent(id);
    }
}

