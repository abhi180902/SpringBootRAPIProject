package com.example.rapip.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.rapip.entity.Student;

public interface StudentRepository extends JpaRepository<Student, Integer>{

}
