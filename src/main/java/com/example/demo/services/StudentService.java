package com.example.demo.services;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.example.demo.repo.Studentrepo;
import com.example.demo.model.Student;
import java.util.List;
import java.util.Optional;

@Service
public class StudentService {

    @Autowired
    private Studentrepo studentRepo;

    public List<Student> getStudents() {
        return studentRepo.findAll();
    }

    public Student getStudentById(int id) {
        return studentRepo.findById((long) id).orElse(null);
    }

    public Student addStudent(Student student) {
        return studentRepo.save(student);
    }

    public Student updateStudent(int id, Student student) {
        Student existingStudent = studentRepo.findById((long) id).orElse(null);
        if (existingStudent != null) {
            existingStudent.setName(student.getName());
            existingStudent.setAge(student.getAge());
            return studentRepo.save(existingStudent);
        }
        return null;
    }

    public String deleteStudent(int id) {
        if (studentRepo.existsById((long) id)) {
            studentRepo.deleteById((long) id);
            return "Student deleted successfully";
        }
        return "Student not found";
    }
}

