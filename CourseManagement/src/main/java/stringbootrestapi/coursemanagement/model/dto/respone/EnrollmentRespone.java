package stringbootrestapi.coursemanagement.model.dto.respone;

import jakarta.persistence.Column;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import lombok.*;
import stringbootrestapi.coursemanagement.model.entity.Course;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder

public class EnrollmentRespone {
    private Long id;
    private String studentName;
    private Long courseId;
    private String courseTitle;
}
