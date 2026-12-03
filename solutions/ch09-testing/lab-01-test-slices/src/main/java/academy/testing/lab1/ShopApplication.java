package academy.testing.lab1;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * Solution (TODO 1): the main class carries nothing but @SpringBootApplication.
 * - @EnableJpaRepositories was unnecessary: Boot finds repositories in the application's packages by itself.
 * - @EnableScheduling moved to SchedulingConfig, a @Configuration class that slices don't scan.
 */
@SpringBootApplication
public class ShopApplication {
    public static void main(String[] args) {
        SpringApplication.run(ShopApplication.class, args);
    }
}
