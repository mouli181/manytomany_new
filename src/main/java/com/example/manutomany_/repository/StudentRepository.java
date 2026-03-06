package com.example.manutomany_.repository;


import com.example.manutomany_.entity.Student;
import org.springframework.data.jpa.repository.JpaRepository;

public interface StudentRepository extends JpaRepository<Student, Long> {
}

