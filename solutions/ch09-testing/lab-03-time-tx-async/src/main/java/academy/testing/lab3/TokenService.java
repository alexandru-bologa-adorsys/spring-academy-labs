package academy.testing.lab3;

import org.springframework.stereotype.Service;

import java.time.Clock;
import java.time.Duration;
import java.time.Instant;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;

/**
 * Solution (TODO 1): "now" comes from an injected Clock. Production uses Clock.systemUTC() (see ClockConfig);
 * tests replace it with a clock they control, so "15 minutes later" takes no time at all.
 */
@Service
public class TokenService {

    static final Duration TTL = Duration.ofMinutes(15);

    private final Map<String, Instant> tokens = new ConcurrentHashMap<>();
    private final Clock clock;

    public TokenService(Clock clock) {
        this.clock = clock;
    }

    public Token issue(String user) {
        Token token = new Token(UUID.randomUUID().toString(), Instant.now(clock).plus(TTL));
        tokens.put(token.value(), token.expiresAt());
        return token;
    }

    public boolean isValid(String value) {
        Instant expiresAt = tokens.get(value);
        return expiresAt != null && Instant.now(clock).isBefore(expiresAt);
    }
}
