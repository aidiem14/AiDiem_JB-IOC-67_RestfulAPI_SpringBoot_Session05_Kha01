package stringbootrestapi.coursemanagement.controller;

import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import stringbootrestapi.coursemanagement.model.dto.request.StudentEnrollmentRequest;
import stringbootrestapi.coursemanagement.model.dto.request.StudentRequest;
import stringbootrestapi.coursemanagement.model.dto.respone.ApiRespone;
import stringbootrestapi.coursemanagement.service.StudentEnrollmentService;

@RestController
@RequestMapping("/students")
public class StudentController {

    private final StudentEnrollmentService studentEnrollmentService;

    public StudentController(StudentEnrollmentService studentEnrollmentService) {
        this.studentEnrollmentService = studentEnrollmentService;
    }

    @PostMapping
    public ResponseEntity<ApiRespone<Void>> createStudent(@Valid @RequestBody StudentRequest request) {
        studentEnrollmentService.createStudent(request);
        ApiRespone<Void> response = ApiRespone.<Void>builder()
                .success(true)
                .message("Student Created Successfully")
                .data(null)
                .build();
        return ResponseEntity.ok(response);
    }

    @PostMapping("/enrollments")
    public ResponseEntity<ApiRespone<Void>> enrollStudent(@Valid @RequestBody StudentEnrollmentRequest request) {
        try {
            studentEnrollmentService.enrollStudent(request);
            ApiRespone<Void> response = ApiRespone.<Void>builder()
                    .success(true)
                    .message("Student Enrolled Successfully")
                    .data(null)
                    .build();
            return ResponseEntity.ok(response);
        } catch (RuntimeException e) {
            return ResponseEntity.status(400).body(new ApiRespone<>(false, e.getMessage(), null));
        }
    }
}
