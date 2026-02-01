package com.learn.project.md3_ss3.services;

import com.learn.project.md3_ss3.models.Entities.Courses;
import com.learn.project.md3_ss3.models.Entities.Instructors;
import com.learn.project.md3_ss3.models.dto.InstructorDetail;
import com.learn.project.md3_ss3.models.responses.ApiResponse;
import com.learn.project.md3_ss3.repositories.CourseRepository;
import com.learn.project.md3_ss3.repositories.InstructorRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class InstructorService {
    @Autowired
    private InstructorRepository instructorRepository;

    @Autowired
    private CourseRepository courseRepository;

    public ApiResponse<List<Instructors>> getAllInstructors() {
        return new ApiResponse<>(true, "Lấy danh sách giảng viên thành công", instructorRepository.findAll());
    }

    public ApiResponse<Instructors> getInstructorById(Long id) {
        Instructors instructor = instructorRepository.findById(id).orElseThrow(() -> new RuntimeException("Không tìm thấy giảng viên"));
        return new ApiResponse<>(true, "Tìm giảng viên thành công", instructor);
    }

    public ApiResponse<Instructors> createInstructor(Instructors instructor) {
        return new ApiResponse<>(true, "Thêm giảng viên thành công", instructorRepository.save(instructor));
    }

    public ApiResponse<Instructors> updateInstructor(Instructors instructor, Long id) {
        Instructors instructors = instructorRepository.findById(id).orElseThrow(() -> new RuntimeException("Không tìm thấy giảng viên để cập nhật"));

        instructors.setName(instructor.getName());
        instructors.setEmail(instructor.getEmail());

        return new ApiResponse<>(true, "Cập nhật thành công", instructorRepository.save(instructors));
    }

    public ApiResponse<Void> deleteInstructorById(Long id) {
        if (!instructorRepository.existsById(id)) {
            throw new RuntimeException("Không tìm thấy giảng viên");
        }
        instructorRepository.deleteById(id);
        return new ApiResponse<>(true, "Xóa thành côcng", null);
    }

    public ApiResponse<List<InstructorDetail>> getAllInstructorByCourse() {
        List<Instructors> instructors = instructorRepository.findAll();
        List<InstructorDetail> result = instructors.stream()
                .map(instructor -> {
                    List<Courses> filteredCourses = instructor.getCourses().stream()
                            .filter(c -> "ACTIVE".equalsIgnoreCase(c.getStatus()))
                            .filter(c -> c.getEnrollments() != null && !c.getEnrollments().isEmpty()) // Phải có học viên
                            .collect(Collectors.toList());
                    return new InstructorDetail(instructor.getId(), instructor.getName(), filteredCourses);
                })
                .filter(detail -> !detail.getCourses().isEmpty())
                .collect(Collectors.toList());
        return new ApiResponse<>(true, "Lấy danh sách giảng viên thành công", result);
    }
}
