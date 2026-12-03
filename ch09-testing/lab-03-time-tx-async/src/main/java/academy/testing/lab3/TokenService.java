package academy.testing.lab3;

import org.springframework.stereotype.Service;

import java.time.Duration;
import java.time.Instant;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;

/** Issues short-lived login tokens. */
@Service
public class TokenService {

    static final Duration TTL = Duration.ofMinutes(15);

    private final Map<String, Instant> tokens = new ConcurrentHashMap<>();

    // TODO 1: "now" is hard-wired to the system clock, so no test can check what happens after 15 minutes
    //         (short of sleeping for 15 minutes). Take a java.time.Clock as a constructor argument, use
    //         Instant.now(clock) everywhere, and give the application a Clock bean (Clock.systemUTC()).
    public Token issue(String user) {
        Token token = new Token(UUID.randomUUID().toString(), Instant.now().plus(TTL));
        tokens.put(token.value(), token.expiresAt());
        return token;
    }

    public boolean isValid(String value) {
        Instant expiresAt = tokens.get(value);
        return expiresAt != null && Instant.now().isBefore(expiresAt);
    }
}
