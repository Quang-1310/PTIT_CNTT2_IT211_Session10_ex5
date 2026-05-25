package ra.edu.ptit_cntt2_it211_session10_ex5.model.dto.request;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.*;

@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
public class CheckoutRequest {
    @NotBlank(message = "OrderCode không được để trống")
    private String orderCode;

    @NotNull(message = "Amount không được để trống")
    @Min(value = 1, message = "Amount phải lớn hơn 0")
    private Double amount;
}
