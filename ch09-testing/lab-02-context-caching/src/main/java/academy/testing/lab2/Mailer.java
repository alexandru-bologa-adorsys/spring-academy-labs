package academy.testing.lab2;

import org.springframework.stereotype.Component;

/** Sends real emails. Tests replace it with a mock. */
@Component
public class Mailer {
    public void send(String to, String text) {
        throw new IllegalStateException("No real emails in tests!");
    }
}
