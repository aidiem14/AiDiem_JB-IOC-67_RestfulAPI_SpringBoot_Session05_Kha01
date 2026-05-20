package stringbootrestapi.coursemanagement.service.Impl;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import stringbootrestapi.coursemanagement.model.dto.request.EnrollmentRequest;
import stringbootrestapi.coursemanagement.model.dto.respone.EnrollmentRespone;
import stringbootrestapi.coursemanagement.model.entity.Course;
import stringbootrestapi.coursemanagement.model.entity.StudentEnrollment;
import stringbootrestapi.coursemanagement.repository.CourseRepository;
import stringbootrestapi.coursemanagement.repository.StudentEnrollmentRepository;
import stringbootrestapi.coursemanagement.service.EnrollmentService;

import java.util.List;

@Service
public class EnrollmentServiceImpl implements EnrollmentService {

    private final StudentEnrollmentRepository studentEnrollmentRepository;
    private final CourseRepository courseRepository;

    @Autowired
    public EnrollmentServiceImpl(StudentEnrollmentRepository studentEnrollmentRepository, CourseRepository courseRepository) {
        this.studentEnrollmentRepository = studentEnrollmentRepository;
        this.courseRepository = courseRepository;
    }

    @Override
    public List<EnrollmentRespone> getAllEnrollments() {
        return studentEnrollmentRepository.findAll().stream()
                .map(en -> EnrollmentRespone.builder()
                        .id(en.getId())
                        .studentName(en.getStudentName())
                        .courseId(en.getCourseId().getId())
                        .courseTitle(en.getCourseId().getTitle())
                        .build())
                .toList();
    }

    @Override
    public EnrollmentRespone createEnrollment(EnrollmentRequest request) {
        Course course = courseRepository.findById(request.getCourseId())
                .orElseThrow(() -> new RuntimeException("Lỗi: Không tìm thấy Khóa học với ID " + request.getCourseId()));

        StudentEnrollment studentEnrollment = StudentEnrollment.builder()
                .id((long) (studentEnrollmentRepository.findAll().size() + 1001))
                .studentName(request.getStudentName())
                .courseId(course)
                .build();

        studentEnrollmentRepository.findAll().add(studentEnrollment);

        return EnrollmentRespone.builder()
                .id(studentEnrollment.getId())
                .studentName(studentEnrollment.getStudentName())
                .courseId(course.getId())
                .courseTitle(course.getTitle())
                .build();
    }
}
