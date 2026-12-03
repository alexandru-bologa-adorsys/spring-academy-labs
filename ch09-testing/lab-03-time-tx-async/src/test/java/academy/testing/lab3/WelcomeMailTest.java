package academy.testing.lab3;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import static org.assertj.core.api.Assertions.assertThat;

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

    // TODO 3: the mail is sent on another thread, so it isn't there yet when the assertion runs.
    //         Don't add Thread.sleep (too slow when it's long, flaky when it's short). Wait for the condition
    //         with Awaitility instead: await().atMost(...).untilAsserted(...). Awaitility is already on the
    //         test classpath.
    @Test
    @DisplayName("TODO 3: a subscriber gets a welcome mail")
    void subscriberGetsWelcomeMail() {
        newsletter.subscribe("eve@example.com");
        assertThat(mailer.sent()).contains("eve@example.com");
    }
}
