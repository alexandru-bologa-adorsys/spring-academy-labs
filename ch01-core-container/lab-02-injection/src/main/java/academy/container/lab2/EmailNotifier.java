package academy.container.lab2;

import org.springframework.stereotype.Component;

import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

@Component("email")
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
