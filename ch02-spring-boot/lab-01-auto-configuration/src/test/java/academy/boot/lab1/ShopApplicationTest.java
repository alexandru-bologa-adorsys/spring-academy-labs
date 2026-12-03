package academy.boot.lab1;

import academy.boot.lab1.app.ShopApplication;
import academy.boot.lab1.audit.AuditClient;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.context.ApplicationContext;

import static org.assertj.core.api.Assertions.assertThat;

/** Starts the real application, which only scans academy.boot.lab1.app. */
@SpringBootTest(classes = ShopApplication.class)
class ShopApplicationTest {

    @Autowired ApplicationContext context;

    @Test
    @DisplayName("TODO 3: the application gets an AuditClient from the starter, configured from application.properties")
    void starterIsPickedUp() {
        assertThat(context.getBeansOfType(AuditClient.class)).hasSize(1);
        assertThat(context.getBean(AuditClient.class).endpoint()).isEqualTo("https://audit.shop.internal/events");
    }
}
