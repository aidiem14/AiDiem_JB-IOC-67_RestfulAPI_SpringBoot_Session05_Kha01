package stringbootrestapi.coursemanagement.model.dto.request;

import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder

public class InstructorRequest {
    @NotBlank(message = "Tên giảng viên không được để trống")
    private String name;

    @NotBlank(message = "Email giảng viên không được để trống")
    private String email;
}
