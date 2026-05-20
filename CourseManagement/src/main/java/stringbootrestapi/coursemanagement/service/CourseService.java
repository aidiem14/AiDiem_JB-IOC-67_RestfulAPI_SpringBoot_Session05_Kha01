package stringbootrestapi.coursemanagement.service;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Sort;
import stringbootrestapi.coursemanagement.model.dto.request.CourseCreateRequest;
import stringbootrestapi.coursemanagement.model.dto.request.CourseRequest;
import stringbootrestapi.coursemanagement.model.dto.request.CourseUpdateRequest;
import stringbootrestapi.coursemanagement.model.dto.respone.CourseRespone;

import java.util.List;

public interface CourseService {
    List<CourseRespone> getAllCourses();
    CourseRespone getCourseById(Long id);
    CourseRespone createCourse(CourseCreateRequest request);
    CourseRespone updateCourse(Long id, CourseUpdateRequest request);
    CourseRespone deleteCourseById(Long id);
    Page<CourseRespone> getPagedCourses(int page, int size, String sortBy, Sort.Direction direction);
}
