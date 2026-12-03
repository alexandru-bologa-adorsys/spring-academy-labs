package academy.aop.lab2;

import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class BookingService {

    private final JdbcTemplate jdbc;
    private final SeatMap seatMap;

    public BookingService(JdbcTemplate jdbc, SeatMap seatMap) {
        this.jdbc = jdbc;
        this.seatMap = seatMap;
    }

    /** Saves the booking, then confirms the seat. If confirming fails, the booking row must not survive. */
    @Retry
    @Transactional
    public void book(String seat) {
        jdbc.update("insert into booking(seat) values (?)", seat);
        seatMap.confirm(seat);
    }

    /** Same, but for partners that accept a longer wait. */
    @Retry(maxAttempts = 5)
    @Transactional
    public void bookPatiently(String seat) {
        jdbc.update("insert into booking(seat) values (?)", seat);
        seatMap.confirm(seat);
    }

    public int bookings(String seat) {
        return jdbc.queryForObject("select count(*) from booking where seat = ?", Integer.class, seat);
    }
}
