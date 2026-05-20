package stringbootrestapi.coursemanagement.model.dto.request;

import jakarta.validation.constraints.NotBlank;
import lombok.*;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class StudentRequest {
    @NotBlank(message = "Tên sinh viên không được để trống")
    private String name;

    private String email;
}
