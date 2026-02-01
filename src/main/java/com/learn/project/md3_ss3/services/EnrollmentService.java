package com.learn.project.md3_ss3.services;

import com.learn.project.md3_ss3.models.Entities.Courses;
import com.learn.project.md3_ss3.models.Entities.Enrollments;
import com.learn.project.md3_ss3.models.dto.EnrollCourseRequest;
import com.learn.project.md3_ss3.models.dto.EnrollmentDetail;
import com.learn.project.md3_ss3.models.responses.ApiResponse;
import com.learn.project.md3_ss3.repositories.CourseRepository;
import com.learn.project.md3_ss3.repositories.EnrollmentRepository;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class EnrollmentService {
    @Autowired
    private EnrollmentRepository enrollmentRepository;
    @Autowired
    private CourseRepository courseRepository;

    public ApiResponse<List<Enrollments>> getAllEnrollments() {
        return new ApiResponse<>(true, "Lấy danh sách đăng ký thành công", enrollmentRepository.findAll());
    }

    public ApiResponse<Enrollments> getEnrollmentById(Long id) {
        Enrollments enrollment = enrollmentRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Không tìm thấy bản ghi đăng ký với ID: " + id));
        return new ApiResponse<>(true, "Tìm bản ghi đăng ký thành công", enrollment);
    }

    public ApiResponse<Enrollments> createEnrollment(Enrollments enrollment) {
        return new ApiResponse<>(true, "Đăng ký khóa học thành công", enrollmentRepository.save(enrollment));
    }

    public ApiResponse<Enrollments> updateEnrollment(Long id, Enrollments details) {
        Enrollments existing = enrollmentRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Không tìm thấy bản ghi để cập nhật"));

        // Cập nhật các trường cần thiết
        existing.setStudentName(details.getStudentName());
        existing.setCourses(details.getCourses());

        return new ApiResponse<>(true, "Cập nhật đăng ký thành công", enrollmentRepository.save(existing));
    }

    public ApiResponse<Void> deleteEnrollmentById(Long id) {
        if (!enrollmentRepository.existsById(id)) {
            throw new RuntimeException("Không tìm thấy bản ghi để xóa");
        }
        enrollmentRepository.deleteById(id);
        return new ApiResponse<>(true, "Xóa bản ghi đăng ký thành công", null);
    }

    @Transactional
    public ApiResponse<EnrollmentDetail> enrollCourse(EnrollCourseRequest request) {
        Courses course = courseRepository.findById(request.getCourseId()).orElseThrow(() -> new RuntimeException("Khóa học không tồn tại!"));

        if (!course.getStatus().equalsIgnoreCase("active")) {
            throw new RuntimeException("Khóa học hiện không hoạt dđộng!");
        }

        if (course.getEnrollments().isEmpty()) {
            throw new RuntimeException("Khóa học chưa có giảng viên!");
        }

        Enrollments enrollment = new Enrollments();
        enrollment.setStudentName(request.getStudentName());
        enrollment.setCourses(course);

        Enrollments savedEnrollment = enrollmentRepository.save(enrollment);

        EnrollmentDetail enrollmentDetail = new EnrollmentDetail(savedEnrollment.getId(),
                savedEnrollment.getStudentName(),
                savedEnrollment.getCourses()
        );
        return new ApiResponse<>(true, "Đăng ký học thành công!", enrollmentDetail);
    }
}
