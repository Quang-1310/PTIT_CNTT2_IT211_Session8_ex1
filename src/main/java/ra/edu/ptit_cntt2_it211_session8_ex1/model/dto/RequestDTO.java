package ra.edu.ptit_cntt2_it211_session8_ex1.model.dto;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@AllArgsConstructor
@NoArgsConstructor
@Data
public class RequestDTO {
    @NotBlank(message ="sku không được để trống")
    private String sku;

    @NotNull(message = "số lượng không được để trống")
    @Min(value = 1, message = "Số lượng phải > 0")
    private Integer quantity;
}
