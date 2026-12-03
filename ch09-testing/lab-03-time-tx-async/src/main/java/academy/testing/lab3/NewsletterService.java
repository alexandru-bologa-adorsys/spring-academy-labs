package academy.testing.lab3;

import org.springframework.stereotype.Service;

@Service
public class NewsletterService {

    private final WelcomeMailer mailer;

    public NewsletterService(WelcomeMailer mailer) {
        this.mailer = mailer;
    }

    public void subscribe(String email) {
        mailer.sendWelcome(email);
    }
}
