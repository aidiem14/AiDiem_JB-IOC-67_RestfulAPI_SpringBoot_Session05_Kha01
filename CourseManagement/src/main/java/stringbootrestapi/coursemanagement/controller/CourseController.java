package stringbootrestapi.coursemanagement.controller;

import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import stringbootrestapi.coursemanagement.model.dto.request.CourseCreateRequest;
import stringbootrestapi.coursemanagement.model.dto.request.CourseRequest;
import stringbootrestapi.coursemanagement.model.dto.request.CourseUpdateRequest;
import stringbootrestapi.coursemanagement.model.dto.respone.ApiRespone;
import stringbootrestapi.coursemanagement.model.dto.respone.CourseRespone;
import stringbootrestapi.coursemanagement.service.CourseService;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Sort;

import java.util.List;

@RestController
@RequestMapping("/courses")
public class CourseController {

    private final CourseService courseService;

    public CourseController(CourseService courseService) {
        this.courseService = courseService;
    }

    @PostMapping
    public ResponseEntity<ApiRespone<Void>> create(@Valid @RequestBody CourseCreateRequest request) {
        try {
            courseService.createCourse(request);
            ApiRespone<Void> response = ApiRespone.<Void>builder()
                    .success(true)
                    .message("Course Created Successfully")
                    .data(null)
                    .build();
            return ResponseEntity.status(201).body(response);
        } catch (RuntimeException e) {
            return ResponseEntity.status(400).body(new ApiRespone<>(false, e.getMessage(), null));
        }
    }

    @PutMapping("/{id}")
    public ResponseEntity<ApiRespone<Void>> update(@PathVariable Long id, @Valid @RequestBody CourseUpdateRequest request) {
        try {
            courseService.updateCourse(id, request);
            ApiRespone<Void> response = ApiRespone.<Void>builder()
                    .success(true)
                    .message("Course Updated Successfully")
                    .data(null)
                    .build();
            return ResponseEntity.ok(response);
        } catch (RuntimeException e) {
            return ResponseEntity.status(400).body(new ApiRespone<>(false, e.getMessage(), null));
        }
    }

    @GetMapping
    public ResponseEntity<ApiRespone<Page<CourseRespone>>> getAllCourses(
            @RequestParam(value = "page", defaultValue = "0", required = false) int page,
            @RequestParam(value = "size", defaultValue = "10", required = false) int size,
            @RequestParam(value = "sortBy", required = false) String sortBy,
            @RequestParam(value = "direction", defaultValue = "DESC", required = false) String direction
    ) {
        Sort.Direction sortDirection = Sort.Direction.fromString(direction.toUpperCase().trim());

        Page<CourseRespone> pagedData = courseService.getPagedCourses(page, size, sortBy, sortDirection);

        ApiRespone<Page<CourseRespone>> response = ApiRespone.<Page<CourseRespone>>builder()
                .success(true)
                .message("Ok")
                .data(pagedData)
                .build();

        return ResponseEntity.ok(response);
    }
}
