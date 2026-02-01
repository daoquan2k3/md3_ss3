package com.learn.project.md3_ss3.models.dto;

import com.learn.project.md3_ss3.models.Entities.Courses;
import lombok.*;

import java.util.List;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
public class InstructorDetail {
    private Long id;
    private String instructorName;
    private List<Courses> courses;
}
