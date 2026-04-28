package com.example.springbootwithdatajpa.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.springbootwithdatajpa.model.Student;


@Repository
public interface  StudentRepository extends JpaRepository<Student, Long> {

}
