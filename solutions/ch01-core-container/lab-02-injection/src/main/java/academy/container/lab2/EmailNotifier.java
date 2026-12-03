package academy.container.lab2;

import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

@Component("email")
@Order(3)   // SOLUTION 2: List injection follows @Order / Ordered; lower comes first. Without it: registration order.
public class EmailNotifier implements Notifier {

    private final List<String> sent = new CopyOnWriteArrayList<>();

    @Override
    public String channel() {
        return "email";
    }

    @Override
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
