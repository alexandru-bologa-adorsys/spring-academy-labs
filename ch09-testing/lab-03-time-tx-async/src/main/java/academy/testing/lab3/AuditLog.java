package academy.testing.lab3;

import org.springframework.stereotype.Component;
import org.springframework.transaction.event.TransactionPhase;
import org.springframework.transaction.event.TransactionalEventListener;

import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

/** Writes an audit entry only for signups that were really committed. */
@Component
public class AuditLog {

    private final List<String> entries = new CopyOnWriteArrayList<>();

    @TransactionalEventListener(phase = TransactionPhase.AFTER_COMMIT)
    void on(MemberSignedUp event) {
        entries.add("signed-up:" + event.email());
    }

    public List<String> entries() {
        return List.copyOf(entries);
    }
}
