package com.example.springbootwithdatajpa.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.example.springbootwithdatajpa.model.Student;
import com.example.springbootwithdatajpa.service.StudentService;

@RestController
public class StudentController {

    @Autowired
    private StudentService studentService;

    @PostMapping("/findAll")
    public List<Student> saveStudent() {
        return studentService.getAllStudent();
    }
    @PostMapping("/save")
    public List<Student> getAll(@RequestBody List<Student> students) {
        return studentService.saveStudent(students);
    }

}
