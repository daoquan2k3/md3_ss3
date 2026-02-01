package com.learn.project.md3_ss3.repositories;

import com.learn.project.md3_ss3.models.Entities.Enrollments;
import org.springframework.data.jpa.repository.JpaRepository;

public interface EnrollmentRepository extends JpaRepository<Enrollments, Long> {
}
