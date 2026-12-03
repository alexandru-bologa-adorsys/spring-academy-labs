package academy.tx.lab2;

import org.springframework.stereotype.Service;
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
     * TODO 1: Run OrderServiceTest. When a payment is declined, the audit entry disappears
     *  together with the order.
     *  - Which transaction does this method run in today?
     *  - Change only the annotation below so the audit entry survives a rollback of the caller.
     *  - Why does this only work because AuditService is a separate bean from OrderService?
     */
    @Transactional
    public void record(String message) {
        entries.save(new AuditEntry(message));
    }
}
