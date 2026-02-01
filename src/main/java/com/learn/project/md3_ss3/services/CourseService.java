package com.learn.project.md3_ss3.services;

import com.learn.project.md3_ss3.models.Entities.Courses;
import com.learn.project.md3_ss3.models.responses.ApiResponse;
import com.learn.project.md3_ss3.repositories.CourseRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CourseService {
    @Autowired
    private CourseRepository courseRepository;

    public ApiResponse<List<Courses>> getAllCourses() {
        List<Courses> courses = courseRepository.findAll();
        return new ApiResponse<>(true, "Lấy danh sách khóa học thành công", courses);
    }

    public ApiResponse<Courses> getCourseById(Long id) {
        Courses course = courseRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Không tìm thấy khóa học với ID: " + id));
        return new ApiResponse<>(true, "Tìm khóa học thành công", course);
    }

    public ApiResponse<Courses> createCourse(Courses course) {
        Courses saved = courseRepository.save(course);
        return new ApiResponse<>(true, "Tạo mới khóa học thành công", saved);
    }

    public ApiResponse<Courses> updateCourse(Long id, Courses courseDetails) {
        Courses existingCourse = courseRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Không tìm thấy khóa học để cập nhật"));

        existingCourse.setTitle(courseDetails.getTitle());
        existingCourse.setStatus(courseDetails.getStatus());

        return new ApiResponse<>(true, "Cập nhật thành công", courseRepository.save(existingCourse));
    }

    public ApiResponse<Void> deleteCourseById(Long id) {
        if (!courseRepository.existsById(id)) {
            throw new RuntimeException("Không tìm thấy ID để xóa");
        }
        courseRepository.deleteById(id);
        return new ApiResponse<>(true, "Xóa khóa học thành công", null);
    }
}
