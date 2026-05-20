package stringbootrestapi.coursemanagement.service.Impl;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import stringbootrestapi.coursemanagement.model.dto.request.InstructorCreateRequest;
import stringbootrestapi.coursemanagement.model.dto.respone.InstructorRespone;
import stringbootrestapi.coursemanagement.model.entity.Instructor;
import stringbootrestapi.coursemanagement.repository.InstructorRepository;
import stringbootrestapi.coursemanagement.service.InstructorService;

import java.util.List;

@Service
public class InstructorServiceImpl implements InstructorService {

    private final InstructorRepository instructorRepository;

    @Autowired
    public InstructorServiceImpl(InstructorRepository instructorRepository) {
        this.instructorRepository = instructorRepository;
    }

    @Override
    public List<InstructorRespone> getAllInstructors() {
        return instructorRepository.findAll().stream()
                .map(this::mapToResponse)
                .toList();
    }

    @Override
    public InstructorRespone getInstructorById(Long id) {
        Instructor instructor = instructorRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Lỗi: Không tìm thấy Giảng viên với ID: " + id));
        return mapToResponse(instructor);
    }

    @Override
    public InstructorRespone createInstructor(InstructorCreateRequest request) {
        Instructor instructorEntity = Instructor.builder()
                .name(request.getName().trim())
                .email(request.getEmail().trim())
                .build();

        Instructor savedInstructor = instructorRepository.save(instructorEntity);
        return mapToResponse(savedInstructor);
    }

    private InstructorRespone mapToResponse(Instructor instructor) {
        return InstructorRespone.builder()
                .id(instructor.getId())
                .name(instructor.getName())
                .email(instructor.getEmail())
                .build();
    }
}