package academy.boot.lab1.app;

import academy.boot.lab1.audit.AuditClient;
import org.springframework.beans.factory.ObjectProvider;
import org.springframework.stereotype.Service;

@Service
public class CheckoutService {

    private final ObjectProvider<AuditClient> audit;

    public CheckoutService(ObjectProvider<AuditClient> audit) {
        this.audit = audit;
    }

    public void checkout(String orderId) {
        audit.ifAvailable(client -> client.record("checkout " + orderId));
    }
}
