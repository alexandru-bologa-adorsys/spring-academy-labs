package academy.boot.lab3;

import java.time.Instant;

/** What the API returns for an order. 'note' is often null. */
public record OrderView(String id, Money total, Instant placedAt, String note) {
}
