package com.example.manutomany_.repository;


import com.example.manutomany_.entity.Course;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CourseRepository extends JpaRepository<Course, Long> {
}
