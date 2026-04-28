package com.example.springbootwithdatajpa.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.example.springbootwithdatajpa.model.Student;
import com.example.springbootwithdatajpa.service.StudentService;

import java.util.List;

@RestController
public class StudentController {

    @Autowired
    private StudentService studentService;

    @PostMapping("/findAll")
    public List<Student> saveStudent() {
        return studentService.getAllStudent();
    }
    @PostMapping("/all")
    public List<Student> getAll(@RequestBody List<Student> students) {
        return studentService.saveStudent(students);
    }

}
