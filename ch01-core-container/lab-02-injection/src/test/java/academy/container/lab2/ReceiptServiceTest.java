package academy.container.lab2;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import static org.assertj.core.api.Assertions.assertThat;

@SpringBootTest
class ReceiptServiceTest {

    @Autowired ReceiptService receipts;
    @Autowired EmailNotifier email;
    @Autowired SmsNotifier sms;
    @Autowired Notifier defaultNotifier;

    @BeforeEach
    void clear() {
        email.clear();
        sms.clear();
    }

    @Test
    @DisplayName("TODO 1: receipts go by email")
    void receiptsGoByEmail() {
        receipts.sendReceipt("ana", "Receipt #42");

        assertThat(email.sent()).containsExactly("ana: Receipt #42");
        assertThat(sms.sent()).isEmpty();
    }

    @Test
    @DisplayName("SMS is still the default Notifier for everyone else")
    void smsStaysPrimary() {
        assertThat(defaultNotifier.channel()).isEqualTo("sms");
    }
}
