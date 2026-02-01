package com.learn.project.md3_ss3.models.dto;

import com.learn.project.md3_ss3.models.Entities.Courses;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
public class EnrollmentDetail {
    private Long id;
    private String studentName;
    private Courses course;
}
