package academy.ops.lab2;

import java.math.BigDecimal;

/** channel is one of "web", "mobile", "partner". */
public record Order(String id, String customerId, String channel, BigDecimal amount) {
}
