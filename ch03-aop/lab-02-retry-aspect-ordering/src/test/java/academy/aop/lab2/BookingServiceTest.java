package academy.aop.lab2;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.dao.TransientDataAccessException;
import org.springframework.jdbc.core.JdbcTemplate;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

@SpringBootTest
class BookingServiceTest {

    @Autowired BookingService bookings;
    @Autowired SeatMap seatMap;
    @Autowired JdbcTemplate jdbc;

    @BeforeEach
    void reset() {
        jdbc.update("delete from booking");
        seatMap.reset();
    }

    @Test
    @DisplayName("A booking without failures is saved once")
    void happyPath() {
        bookings.book("A1");
        assertThat(bookings.bookings("A1")).isEqualTo(1);
    }

    @Test
    @DisplayName("TODO 1: after a transient failure and a successful retry, exactly one booking exists")
    void eachAttemptHasItsOwnTransaction() {
        seatMap.failNextCalls(1);
        bookings.book("B2");
        assertThat(seatMap.calls()).isEqualTo(2);
        assertThat(bookings.bookings("B2")).as("rows left by the failed attempt must be rolled back").isEqualTo(1);
    }

    @Test
    @DisplayName("TODO 2: a non-transient error is not retried")
    void noRetryOnPermanentErrors() {
        assertThatThrownBy(() -> bookings.book("X9")).isInstanceOf(IllegalArgumentException.class);
        assertThat(seatMap.calls()).isEqualTo(1);
        assertThat(bookings.bookings("X9")).isZero();
    }

    @Test
    @DisplayName("Retries give up after maxAttempts (guard: passes now, must keep passing)")
    void givesUp() {
        seatMap.failNextCalls(10);
        assertThatThrownBy(() -> bookings.book("C3")).isInstanceOf(TransientDataAccessException.class);
        assertThat(seatMap.calls()).isEqualTo(3);
        assertThat(bookings.bookings("C3")).isZero();
    }

    @Test
    @DisplayName("TODO 3: maxAttempts on the annotation is respected")
    void respectsMaxAttempts() {
        seatMap.failNextCalls(4);
        bookings.bookPatiently("D4");
        assertThat(seatMap.calls()).isEqualTo(5);
        assertThat(bookings.bookings("D4")).isEqualTo(1);
    }
}
