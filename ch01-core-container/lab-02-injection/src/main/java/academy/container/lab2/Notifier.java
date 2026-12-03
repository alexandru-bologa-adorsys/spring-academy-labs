package academy.container.lab2;

public interface Notifier {

    /** Short channel name, such as "sms". */
    String channel();

    void send(String to, String text);
}
