package ra.edu.ptit_cntt2_it211_session10_ex5.model.dto.response;

import lombok.*;

@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
public class ErrorResponse {
    private Integer status;
    private String message;
}
