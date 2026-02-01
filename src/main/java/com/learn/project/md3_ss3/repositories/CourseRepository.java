package com.learn.project.md3_ss3.repositories;

import com.learn.project.md3_ss3.models.Entities.Courses;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CourseRepository extends JpaRepository<Courses, Long> {
    Long id(Long id);
}
