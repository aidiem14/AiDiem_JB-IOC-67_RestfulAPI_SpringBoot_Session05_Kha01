package stringbootrestapi.coursemanagement.model.dto.request;

import lombok.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder

public class CourseRequest {
    @NotBlank(message = "Tiêu đề khóa học không được để trống")
    private String title;

    @NotBlank(message = "Trạng thái khóa học không được để trống")
    private String status;

    @NotNull(message = "ID của giảng viên không được để trống")
    private Long instructorId;
}
