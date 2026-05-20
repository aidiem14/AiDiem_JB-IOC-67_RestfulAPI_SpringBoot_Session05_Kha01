package stringbootrestapi.coursemanagement.service;

import stringbootrestapi.coursemanagement.model.dto.request.EnrollmentRequest;
import stringbootrestapi.coursemanagement.model.dto.respone.EnrollmentRespone;

import java.util.List;

public interface EnrollmentService {
    List<EnrollmentRespone> getAllEnrollments();
    EnrollmentRespone createEnrollment(EnrollmentRequest request);
}
