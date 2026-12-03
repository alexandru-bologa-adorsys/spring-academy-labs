package academy.aop.lab2;

import org.springframework.dao.TransientDataAccessResourceException;
import org.springframework.stereotype.Component;

import java.util.concurrent.atomic.AtomicInteger;

/**
 * The external seat reservation system. It is flaky: it can be told to fail the first N calls with a
 * transient error. Seats starting with "X" don't exist.
 */
@Component
public class SeatMap {

    private final AtomicInteger calls = new AtomicInteger();
    private volatile int failuresLeft;

    public void confirm(String seat) {
        calls.incrementAndGet();
        if (seat.startsWith("X")) {
            throw new IllegalArgumentException("No such seat: " + seat);
        }
        if (failuresLeft > 0) {
            failuresLeft--;
            throw new TransientDataAccessResourceException("seat map timed out");
        }
    }

    public void failNextCalls(int n) {
        failuresLeft = n;
    }

    public int calls() {
        return calls.get();
    }

    public void reset() {
        calls.set(0);
        failuresLeft = 0;
    }
}
