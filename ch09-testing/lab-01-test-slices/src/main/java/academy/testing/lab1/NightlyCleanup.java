package academy.testing.lab1;

import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

@Component
public class NightlyCleanup {

    @Scheduled(cron = "0 0 3 * * *")
    public void run() {
        // deletes abandoned carts
    }
}
