package com.learn.project.md3_ss3.models.Entities;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.ArrayList;
import java.util.List;

@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
@Entity
public class Courses {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String title;
    private boolean status;

    @ManyToOne
    @JoinColumn(name = "instructor_id")
    private Instructors instructors;

    @OneToMany(mappedBy = "courses", cascade = CascadeType.ALL)
    private List<Enrollments> enrollments = new ArrayList<>();

    public void addEnrollment(Enrollments enrollment) {
        enrollments.add(enrollment);
        enrollment.setCourses(this);
    }
}
