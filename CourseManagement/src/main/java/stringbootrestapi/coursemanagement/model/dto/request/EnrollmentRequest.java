package stringbootrestapi.coursemanagement.model.dto.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder

public class EnrollmentRequest {
    @NotBlank(message = "Tên sinh viên không được để trống")
    private String studentName;

    @NotNull(message = "ID khóa học không được để trống")
    private Long courseId;
}
