package stringbootrestapi.coursemanagement.model.dto.respone;

import lombok.*;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder

public class ApiRespone<T> {
    private boolean success;
    private String message;
    private T data;
}
