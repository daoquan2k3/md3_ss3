package com.learn.project.md3_ss3.repositories;

import com.learn.project.md3_ss3.models.Entities.Instructors;
import org.springframework.data.jpa.repository.JpaRepository;

public interface InstructorRepository extends JpaRepository<Instructors, Long> {
}
