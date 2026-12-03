package academy.boot.lab2;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

/**
 * Today every setting is read with its own @Value, with the defaults repeated wherever the value is used.
 * Once TODO 1 is done, replace these fields with a single injected PaymentProperties (optional, not tested).
 */
@Component
public class PaymentClient {

    @Value("${payments.base-url}")
    private String baseUrl;

    @Value("${payments.timeout:2s}")
    private String timeout;

    public String describe() {
        return "payments at " + baseUrl + " (timeout " + timeout + ")";
    }
}
