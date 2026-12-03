package academy.tx.lab2;

import org.springframework.stereotype.Component;

import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

/**
 * A fake mail server that remembers what it "sent". Sending an email cannot be rolled back.
 */
@Component
public class Mailer {

    private final List<String> sent = new CopyOnWriteArrayList<>();

    public void send(String to, String text) {
        sent.add(to + ": " + text);
    }

    public List<String> sent() {
        return List.copyOf(sent);
    }

    public void clear() {
        sent.clear();
    }
}
