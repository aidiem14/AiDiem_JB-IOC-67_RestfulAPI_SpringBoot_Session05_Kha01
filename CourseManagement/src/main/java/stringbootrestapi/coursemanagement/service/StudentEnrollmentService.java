package stringbootrestapi.coursemanagement.service;

import stringbootrestapi.coursemanagement.model.dto.request.StudentEnrollmentRequest;
import stringbootrestapi.coursemanagement.model.dto.request.StudentRequest;
import stringbootrestapi.coursemanagement.model.entity.Student;

public interface StudentEnrollmentService {
    Student createStudent(StudentRequest request);
    void enrollStudent(StudentEnrollmentRequest request); // Nghiệp vụ cốt lõi của ảnh 1 Bước 2
}
