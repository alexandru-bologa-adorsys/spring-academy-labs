package academy.testing.lab3;

import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

/** Pretends to talk to a slow mail server, on a background thread. */
@Component
public class WelcomeMailer {

    private final List<String> sent = new CopyOnWriteArrayList<>();

    @Async
    public void sendWelcome(String email) {
        try {
            Thread.sleep(300);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            return;
        }
        sent.add(email);
    }

    public List<String> sent() {
        return List.copyOf(sent);
    }
}
