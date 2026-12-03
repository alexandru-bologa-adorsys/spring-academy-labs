package academy.security.lab2;

import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.Map;
import java.util.NoSuchElementException;

@Service
public class InvoiceService {

    private final Map<Long, Invoice> invoices = Map.of(
            1L, new Invoice(1, "alice", new BigDecimal("120.00")),
            2L, new Invoice(2, "bob", new BigDecimal("80.00")));

    /**
     * TODO 2: Any logged-in user can read any invoice by guessing ids (an IDOR, the most common API flaw).
     *         A user may only read their own invoices; ADMINs may read all.
     */
    public Invoice get(long id) {
        Invoice invoice = invoices.get(id);
        if (invoice == null) {
            throw new NoSuchElementException("No invoice " + id);
        }
        return invoice;
    }

    /** TODO 1: This annotation is there, but anyone can pay out. Why is it ignored? */
    @PreAuthorize("hasRole('ADMIN')")
    public String payout(long id) {
        return "paid out invoice " + id;
    }
}
