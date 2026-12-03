package academy.testing.lab3;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.context.TestConfiguration;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Import;
import org.springframework.context.annotation.Primary;

import java.time.Clock;
import java.time.Duration;
import java.time.Instant;
import java.time.ZoneId;
import java.time.ZoneOffset;

import static org.assertj.core.api.Assertions.assertThat;

@SpringBootTest
@Import(TokenServiceTest.TestClockConfig.class)
class TokenServiceTest {

    @Autowired
    TokenService tokens;

    @Autowired
    MutableClock clock;

    @Test
    @DisplayName("a fresh token is valid (guard: passes now, must keep passing)")
    void freshTokenIsValid() {
        Token token = tokens.issue("ana");
        assertThat(tokens.isValid(token.value())).isTrue();
    }

    @Test
    @DisplayName("a token is still valid after 14 minutes (guard: passes now, must keep passing)")
    void validJustBeforeExpiry() {
        Token token = tokens.issue("ana");
        clock.advance(Duration.ofMinutes(14));
        assertThat(tokens.isValid(token.value())).isTrue();
    }

    @Test
    @DisplayName("TODO 1: a token expires after 15 minutes")
    void expiresAfterFifteenMinutes() {
        Token token = tokens.issue("ana");
        clock.advance(Duration.ofMinutes(16));
        assertThat(tokens.isValid(token.value())).isFalse();
    }

    /** Test-only clock. @Primary wins over the application's own Clock bean once there is one. */
    @TestConfiguration
    static class TestClockConfig {
        @Bean
        @Primary
        MutableClock testClock() {
            return new MutableClock(Instant.parse("2026-01-01T09:00:00Z"));
        }
    }

    static class MutableClock extends Clock {
        private volatile Instant now;

        MutableClock(Instant start) {
            this.now = start;
        }

        void advance(Duration duration) {
            now = now.plus(duration);
        }

        @Override
        public Instant instant() {
            return now;
        }

        @Override
        public ZoneId getZone() {
            return ZoneOffset.UTC;
        }

        @Override
        public Clock withZone(ZoneId zone) {
            return this;
        }
    }
}
