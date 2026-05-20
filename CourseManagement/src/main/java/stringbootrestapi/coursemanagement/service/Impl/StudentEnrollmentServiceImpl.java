package stringbootrestapi.coursemanagement.service.Impl;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import stringbootrestapi.coursemanagement.model.dto.request.StudentEnrollmentRequest;
import stringbootrestapi.coursemanagement.model.dto.request.StudentRequest;
import stringbootrestapi.coursemanagement.model.entity.Course;
import stringbootrestapi.coursemanagement.model.entity.Student;
import stringbootrestapi.coursemanagement.model.entity.StudentEnrollment;
import stringbootrestapi.coursemanagement.repository.CourseRepository;
import stringbootrestapi.coursemanagement.repository.StudentEnrollmentRepository;
import stringbootrestapi.coursemanagement.repository.StudentRepository;
import stringbootrestapi.coursemanagement.service.StudentEnrollmentService;

@Service
public class StudentEnrollmentServiceImpl implements StudentEnrollmentService {

    private final StudentRepository studentRepository;
    private final CourseRepository courseRepository;
    private final StudentEnrollmentRepository studentEnrollmentRepository;

    @Autowired
    public StudentEnrollmentServiceImpl(StudentRepository studentRepository,
                                        CourseRepository courseRepository,
                                        StudentEnrollmentRepository studentEnrollmentRepository) {
        this.studentRepository = studentRepository;
        this.courseRepository = courseRepository;
        this.studentEnrollmentRepository = studentEnrollmentRepository;
    }

    @Override
    public Student createStudent(StudentRequest request) {
        String email = (request.getEmail() != null && !request.getEmail().isBlank())
                ? request.getEmail().trim()
                : request.getName().toLowerCase().replaceAll("\\s+", "") + "@gmail.com";

        Student student = Student.builder()
                .name(request.getName().trim())
                .email(email)
                .build();
        return studentRepository.save(student);
    }

    @Override
    public void enrollStudent(StudentEnrollmentRequest request) {
        Student student = studentRepository.findById(request.getStudentId())
                .orElseThrow(() -> new RuntimeException("Lỗi: Không tìm thấy Sinh viên với ID: " + request.getStudentId()));

        Course course = courseRepository.findById(request.getCourseId())
                .orElseThrow(() -> new RuntimeException("Lỗi: Không tìm thấy Khóa học với ID: " + request.getCourseId()));

        StudentEnrollment enrollment = StudentEnrollment.builder()
                .studentId(student)
                .courseId(course)
                .build();

        studentEnrollmentRepository.save(enrollment);
    }
}
