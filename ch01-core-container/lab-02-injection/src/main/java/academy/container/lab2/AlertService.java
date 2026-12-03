package academy.container.lab2;

import org.springframework.stereotype.Service;

import java.util.List;

/**
 * Outage alerts go out on every channel, fastest first: push, then sms, then email.
 *
 * TODO 2: Run AlertServiceTest. All channels are used, but in the wrong order.
 *  - In what order does Spring inject a List of beans by default?
 *  - Fix the order WITHOUT sorting or reordering anything in this class: the order belongs
 *    to the notifiers, so that every List<Notifier> in the app gets it.
 */
@Service
public class AlertService {

    private final List<Notifier> notifiers;

    public AlertService(List<Notifier> notifiers) {
        this.notifiers = notifiers;
    }

    public List<String> alert(String to, String text) {
        notifiers.forEach(n -> n.send(to, text));
        return notifiers.stream().map(Notifier::channel).toList();
    }
}
