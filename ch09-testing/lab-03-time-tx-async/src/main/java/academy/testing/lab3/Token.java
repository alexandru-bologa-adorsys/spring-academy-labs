package academy.testing.lab3;

import java.time.Instant;

public record Token(String value, Instant expiresAt) {
}
