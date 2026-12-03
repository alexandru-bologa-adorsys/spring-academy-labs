package academy.tx.lab2;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;

/**
 * Compliance requirement: every attempt to place an order is audited,
 * including attempts that fail. The audit trail must never be lost.
 */
@Service
public class AuditService {

    private final AuditEntryRepository entries;

    public AuditService(AuditEntryRepository entries) {
        this.entries = entries;
    }

    /**
     * SOLUTION 1: with the default REQUIRED, record() joins the caller's transaction and is rolled
     * back with it. REQUIRES_NEW suspends the caller's transaction and runs this write in its own,
     * which commits independently. This only works because OrderService calls AuditService through
     * its proxy; a this.record() call inside OrderService would ignore the annotation.
     * Cost: REQUIRES_NEW holds a second DB connection while the outer one is suspended.
     */
    @Transactional(propagation = Propagation.REQUIRES_NEW)
    public void record(String message) {
        entries.save(new AuditEntry(message));
    }
}
