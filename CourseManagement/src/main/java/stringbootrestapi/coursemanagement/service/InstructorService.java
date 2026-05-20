package stringbootrestapi.coursemanagement.service;

import stringbootrestapi.coursemanagement.model.dto.request.InstructorCreateRequest;
import stringbootrestapi.coursemanagement.model.dto.respone.InstructorRespone;
import java.util.List;

public interface InstructorService {
    List<InstructorRespone> getAllInstructors();
    InstructorRespone getInstructorById(Long id);
    InstructorRespone createInstructor(InstructorCreateRequest request);
}
