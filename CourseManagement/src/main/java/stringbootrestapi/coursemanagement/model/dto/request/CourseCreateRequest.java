package stringbootrestapi.coursemanagement.model.dto.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.*;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class CourseCreateRequest {
    @NotBlank(message = "Tiêu đề không được để trống")
    private String title;

    @NotBlank(message = "Trạng thái không được để trống")
    private String status;

    @NotNull(message = "ID giảng viên không được để trống")
    private Long instructorId;
}
