package academy.container.lab2;

import org.springframework.stereotype.Service;

/**
 * Receipts are long and must go by email.
 *
 * TODO 1: Run ReceiptServiceTest. Receipts are sent by SMS.
 *  - Explain how Spring chose the SmsNotifier for this constructor parameter.
 *  - Make receipts go by email. Do not remove @Primary from SmsNotifier (other services rely on it)
 *    and do not depend on the EmailNotifier class directly: keep the Notifier interface.
 *  - Bonus: renaming the parameter to "email" looks like it should work. Try it. Why doesn't it?
 */
@Service
public class ReceiptService {

    private final Notifier notifier;

    public ReceiptService(Notifier notifier) {
        this.notifier = notifier;
    }

    public void sendReceipt(String customer, String receipt) {
        notifier.send(customer, receipt);
    }
}
