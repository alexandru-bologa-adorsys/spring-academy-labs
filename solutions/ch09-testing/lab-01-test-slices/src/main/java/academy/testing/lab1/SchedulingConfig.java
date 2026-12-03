package academy.testing.lab1;

import org.springframework.context.annotation.Configuration;
import org.springframework.scheduling.annotation.EnableScheduling;

/** Solution (TODO 1): scheduling is switched on for the application, but not for test slices. */
@Configuration
@EnableScheduling
public class SchedulingConfig {
}
