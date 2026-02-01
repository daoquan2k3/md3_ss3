package com.learn.project.md3_ss3.models.Entities;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.ArrayList;
import java.util.List;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@Entity
public class Instructors {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;
    private String name;
    private String email;

    @OneToMany(mappedBy = "instructors", cascade = CascadeType.ALL)
    private List<Courses> courses = new ArrayList<>();

    public void addCourse(Courses course) {
        courses.add(course);
        course.setInstructors(this); // Thiết lập quan hệ 2 chiều
    }
}
