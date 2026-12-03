package academy.web.lab3;

import java.math.BigDecimal;

public record Quote(String sku, BigDecimal price, String currency) {
}
