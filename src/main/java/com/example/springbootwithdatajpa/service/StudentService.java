package com.example.springbootwithdatajpa.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.springbootwithdatajpa.model.Student;
import com.example.springbootwithdatajpa.repository.StudentRepository;

@Service
public class StudentService {

    @Autowired
    private StudentRepository studentRepository;

    public List<Student> getAllStudent() {
        return studentRepository.findAll();
    }

    public List<Student> saveStudent(List<Student> student) {
        return studentRepository.saveAll(student);
    }

    public boolean deleteStudent(Long id) {
        studentRepository.deleteById(id);
        return true;
    }

    public boolean student(Long id) {
        studentRepository.findById(id);
        return true;
    }
}
