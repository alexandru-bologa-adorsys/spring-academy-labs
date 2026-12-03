package academy.security.lab2;

import java.math.BigDecimal;

public record Invoice(long id, String owner, BigDecimal amount) {
}
