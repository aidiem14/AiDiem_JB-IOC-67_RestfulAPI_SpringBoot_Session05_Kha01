package stringbootrestapi.coursemanagement.model.dto.respone;

import jakarta.persistence.Column;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import lombok.*;
import stringbootrestapi.coursemanagement.model.entity.Instructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder

public class CourseRespone {
    private Long id;
    private String title;
    private String status;
    private Long instructorId;
    private String instructorName;
}
