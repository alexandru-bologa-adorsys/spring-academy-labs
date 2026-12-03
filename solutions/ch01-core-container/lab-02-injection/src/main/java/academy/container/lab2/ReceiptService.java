package academy.container.lab2;

import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Service;

/**
 * SOLUTION 1: Spring resolves by type first: three Notifier candidates. @Primary breaks the tie
 * before the parameter name is ever considered, which is why renaming the parameter to "email"
 * does NOT help here (the name is only a last resort when there is no primary). An explicit
 * @Qualifier narrows the candidates first, so it wins over @Primary.
 * (For a reusable, typo-proof version, create a custom @Email qualifier annotation.)
 */
@Service
public class ReceiptService {

    private final Notifier notifier;

    public ReceiptService(@Qualifier("email") Notifier notifier) {
        this.notifier = notifier;
    }

    public void sendReceipt(String customer, String receipt) {
        notifier.send(customer, receipt);
    }
}
