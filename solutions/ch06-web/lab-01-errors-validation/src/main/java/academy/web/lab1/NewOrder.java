package academy.web.lab1;

import jakarta.validation.Valid;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;

import java.util.List;

/** Solution (TODO 1): constraints on the record components; @Valid cascades into each line. */
public record NewOrder(@NotBlank String customerId, @NotEmpty List<@Valid Line> lines) {

    public record Line(@NotBlank String sku, @Min(1) int quantity) {
    }
}
