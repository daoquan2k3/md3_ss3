package com.learn.project.md3_ss3.controllers;

import com.learn.project.md3_ss3.models.Entities.Enrollments;
import com.learn.project.md3_ss3.models.dto.EnrollCourseRequest;
import com.learn.project.md3_ss3.models.dto.EnrollmentDetail;
import com.learn.project.md3_ss3.models.responses.ApiResponse;
import com.learn.project.md3_ss3.services.EnrollmentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/enrollments")
public class EnrollmentController {
    @Autowired
    private EnrollmentService enrollmentService;

    @GetMapping
    public ResponseEntity<ApiResponse<List<Enrollments>>> getAll() {
        try {
            return ResponseEntity.ok(enrollmentService.getAllEnrollments());
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body(new ApiResponse<>(false, "Lỗi máy chủ: " + e.getMessage(), null));
        }
    }

    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<Enrollments>> getById(@PathVariable Long id) {
        try {
            return ResponseEntity.ok(enrollmentService.getEnrollmentById(id));
        } catch (RuntimeException e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(new ApiResponse<>(false, e.getMessage(), null));
        }
    }

    @PostMapping
    public ResponseEntity<ApiResponse<Enrollments>> create(@RequestBody Enrollments enrollment) {
        try {
            return ResponseEntity.status(HttpStatus.CREATED)
                    .body(enrollmentService.createEnrollment(enrollment));
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                    .body(new ApiResponse<>(false, "Dữ liệu không hợp lệ", null));
        }
    }

    @PutMapping("/{id}")
    public ResponseEntity<ApiResponse<Enrollments>> update(@PathVariable Long id, @RequestBody Enrollments enrollment) {
        try {
            return ResponseEntity.ok(enrollmentService.updateEnrollment(id, enrollment));
        } catch (RuntimeException e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(new ApiResponse<>(false, e.getMessage(), null));
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                    .body(new ApiResponse<>(false, "Cập nhật thất bại", null));
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponse<Void>> delete(@PathVariable Long id) {
        try {
            return ResponseEntity.ok(enrollmentService.deleteEnrollmentById(id));
        } catch (RuntimeException e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(new ApiResponse<>(false, e.getMessage(), null));
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body(new ApiResponse<>(false, "Không thể xóa bản ghi", null));
        }
    }

    @PostMapping("/enroll-course")
    public ResponseEntity<ApiResponse<EnrollmentDetail>> enrollCourse(@RequestBody EnrollCourseRequest request) throws Exception {
        try {
            ApiResponse<EnrollmentDetail> response = enrollmentService.enrollCourse(request);
            return ResponseEntity.status(HttpStatus.CREATED).body(response);
        } catch (RuntimeException e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                    .body(new ApiResponse<>(false, e.getMessage(), null));
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body(new ApiResponse<>(false, "Lỗi hệ thống không xác định", null));
        }
    }
}