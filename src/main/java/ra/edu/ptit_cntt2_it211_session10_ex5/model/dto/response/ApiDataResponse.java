package ra.edu.ptit_cntt2_it211_session10_ex5.model.dto.response;

import lombok.*;
import org.springframework.http.HttpStatus;

@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
public class ApiDataResponse<T> {
    private Boolean success;
    private String message;
    private T data;
    private HttpStatus status;
}
