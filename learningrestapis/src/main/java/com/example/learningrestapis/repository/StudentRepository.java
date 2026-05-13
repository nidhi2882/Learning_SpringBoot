package com.example.learningrestapis.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.learningrestapis.entity.Student;
@Repository
public interface StudentRepository extends JpaRepository<Student,Long>{

}
