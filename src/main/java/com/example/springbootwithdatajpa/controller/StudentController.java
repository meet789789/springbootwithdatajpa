package com.example.springbootwithdatajpa.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.example.springbootwithdatajpa.model.Student;
import com.example.springbootwithdatajpa.service.StudentService;

@RestController
public class StudentController {

    @Autowired
    private StudentService studentService;

    public StudentController() {
    }

    @PostMapping("/findAll")
    public List<Student> getAll() {
        return studentService.getAllStudent();
    }
    @PostMapping("/save")
    public List<Student> saveStudent(@RequestBody List<Student> students) {
        return studentService.saveStudent(students);
    }

    @DeleteMapping("/delete/{id}")
    public boolean deleteStudent(@PathVariable Long id) {
        return studentService.deleteStudent(id);
    }

    @PostMapping("/student/{id}")
    public boolean findStudentById(@PathVariable Long id) {
        return studentService.student(id);
    }
}
