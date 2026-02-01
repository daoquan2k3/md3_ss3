package com.learn.project.md3_ss3.controllers;

import com.learn.project.md3_ss3.models.Entities.Instructors;
import com.learn.project.md3_ss3.models.dto.InstructorDetail;
import com.learn.project.md3_ss3.models.responses.ApiResponse;
import com.learn.project.md3_ss3.services.InstructorService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/instructors")
public class InstructorController {

    @Autowired
    private InstructorService instructorService;

    @GetMapping
    public ResponseEntity<ApiResponse<List<Instructors>>> getAll() {
        try {
            return ResponseEntity.ok(instructorService.getAllInstructors());
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body(new ApiResponse<>(false, "Lỗi khi lấy danh sách: " + e.getMessage(), null));
        }
    }

    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<Instructors>> getById(@PathVariable Long id) {
        try {
            return ResponseEntity.ok(instructorService.getInstructorById(id));
        } catch (RuntimeException e) {
            // Trả về 404 nếu không tìm thấy giảng viên
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(new ApiResponse<>(false, e.getMessage(), null));
        }
    }

    @PostMapping
    public ResponseEntity<ApiResponse<Instructors>> create(@RequestBody Instructors instructor) {
        try {
            return ResponseEntity.status(HttpStatus.CREATED)
                    .body(instructorService.createInstructor(instructor));
        } catch (Exception e) {
            // Trả về 400 nếu dữ liệu đầu vào không hợp lệ
            return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                    .body(new ApiResponse<>(false, "Thêm mới thất bại: " + e.getMessage(), null));
        }
    }

    @PutMapping("/{id}")
    public ResponseEntity<ApiResponse<Instructors>> update(@PathVariable Long id, @RequestBody Instructors instructor) {
        try {
            return ResponseEntity.ok(instructorService.updateInstructor(instructor, id));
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
            return ResponseEntity.ok(instructorService.deleteInstructorById(id));
        } catch (RuntimeException e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(new ApiResponse<>(false, e.getMessage(), null));
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body(new ApiResponse<>(false, "Lỗi khi xóa: " + e.getMessage(), null));
        }
    }

    @GetMapping("/active-with-enrollments")
    public ResponseEntity<ApiResponse<List<InstructorDetail>>> getActiveInstructors() {
        try {
            return ResponseEntity.ok(instructorService.getAllInstructorByCourse());
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body(new ApiResponse<>(false, "Lỗi: " + e.getMessage(), null));
        }
    }
}