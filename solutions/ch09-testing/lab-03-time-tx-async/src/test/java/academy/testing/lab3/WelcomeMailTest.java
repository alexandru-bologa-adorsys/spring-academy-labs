package academy.testing.lab3;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.time.Duration;

import static org.assertj.core.api.Assertions.assertThat;
import static org.awaitility.Awaitility.await;

@SpringBootTest
class WelcomeMailTest {

    @Autowired
    NewsletterService newsletter;

    @Autowired
    WelcomeMailer mailer;

    @Test
    @DisplayName("subscribe does not wait for the mail server (guard: passes now, must keep passing)")
    void subscribeReturnsQuickly() {
        long start = System.nanoTime();
        newsletter.subscribe("dan@example.com");
        assertThat(System.nanoTime() - start).isLessThan(200_000_000L);
    }

    /*
     * Solution (TODO 3): poll until the condition holds, with an upper bound. The test finishes as soon as the
     * mail is there (about 300 ms) and fails with a clear message if it never arrives.
     */
    @Test
    @DisplayName("TODO 3: a subscriber gets a welcome mail")
    void subscriberGetsWelcomeMail() {
        newsletter.subscribe("eve@example.com");
        await().atMost(Duration.ofSeconds(3))
                .untilAsserted(() -> assertThat(mailer.sent()).contains("eve@example.com"));
    }
}
