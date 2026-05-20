package stringbootrestapi.coursemanagement.model.dto.request;

import jakarta.validation.constraints.NotNull;
import lombok.*;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class StudentEnrollmentRequest {
    @NotNull(message = "ID sinh viên không được để trống")
    private Long studentId;

    @NotNull(message = "ID khóa học không được để trống")
    private Long courseId;
}
