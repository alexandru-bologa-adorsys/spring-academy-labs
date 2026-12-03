package academy.container.lab2;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

@SpringBootTest
class AlertServiceTest {

    @Autowired AlertService alerts;
    @Autowired List<Notifier> allNotifiers;

    @Test
    @DisplayName("TODO 2: alerts go push, then sms, then email")
    void fastestFirst() {
        assertThat(alerts.alert("ops", "Database down")).containsExactly("push", "sms", "email");
    }

    @Test
    @DisplayName("TODO 2: the order holds for every List<Notifier> in the app")
    void orderIsGlobal() {
        assertThat(allNotifiers).extracting(Notifier::channel).containsExactly("push", "sms", "email");
    }
}
