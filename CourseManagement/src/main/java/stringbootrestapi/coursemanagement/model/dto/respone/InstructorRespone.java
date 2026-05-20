package stringbootrestapi.coursemanagement.model.dto.respone;

import lombok.*;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder

public class InstructorRespone {
    private Long id;
    private String name;
    private String email;
}
