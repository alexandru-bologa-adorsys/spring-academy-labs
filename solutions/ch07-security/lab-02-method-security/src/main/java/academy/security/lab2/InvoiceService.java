package academy.security.lab2;

import org.springframework.security.access.prepost.PostAuthorize;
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
     * Solution (TODO 2): the rule needs the invoice, so it runs after the method, on the returned object.
     * The method has no side effects, so checking afterwards is safe.
     */
    @PostAuthorize("returnObject.owner == authentication.name or hasRole('ADMIN')")
    public Invoice get(long id) {
        Invoice invoice = invoices.get(id);
        if (invoice == null) {
            throw new NoSuchElementException("No invoice " + id);
        }
        return invoice;
    }

    /** Solution (TODO 1): enforced now that SecurityConfig has @EnableMethodSecurity. */
    @PreAuthorize("hasRole('ADMIN')")
    public String payout(long id) {
        return "paid out invoice " + id;
    }
}
