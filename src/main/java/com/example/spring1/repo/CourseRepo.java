package com.example.spring1.repo;

import com.example.spring1.entity.Course;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface CourseRepo extends JpaRepository<Course,Long> {
     Optional<Course> findById(Long Id);

    Optional<Object> findByName(String name);
}
