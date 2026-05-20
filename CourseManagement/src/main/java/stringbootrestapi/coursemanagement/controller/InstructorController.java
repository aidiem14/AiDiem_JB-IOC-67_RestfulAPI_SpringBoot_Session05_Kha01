package stringbootrestapi.coursemanagement.controller;

import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import stringbootrestapi.coursemanagement.model.dto.request.InstructorCreateRequest;
import stringbootrestapi.coursemanagement.model.dto.respone.ApiRespone;
import stringbootrestapi.coursemanagement.model.dto.respone.InstructorRespone;
import stringbootrestapi.coursemanagement.service.InstructorService;

import java.util.List;

@RestController
@RequestMapping("/instructors")
public class InstructorController {
    private final InstructorService instructorService;

    public InstructorController(InstructorService instructorService) {
        this.instructorService = instructorService;
    }

    @GetMapping
    public ResponseEntity<List<InstructorRespone>> getAllInstructors() {
        return ResponseEntity.ok(instructorService.getAllInstructors());
    }

    @PostMapping
    public ResponseEntity<ApiRespone<InstructorRespone>> create(@Valid @RequestBody InstructorCreateRequest request) {
        try {
            InstructorRespone data = instructorService.createInstructor(request);
            ApiRespone<InstructorRespone> response = ApiRespone.<InstructorRespone>builder()
                    .success(true)
                    .message("Instructor Created Successfully")
                    .data(data)
                    .build();
            return ResponseEntity.status(201).body(response);
        } catch (RuntimeException e) {
            ApiRespone<InstructorRespone> errorResponse = ApiRespone.<InstructorRespone>builder()
                    .success(false)
                    .message(e.getMessage())
                    .data(null)
                    .build();
            return ResponseEntity.status(400).body(errorResponse);
        }
    }
}
