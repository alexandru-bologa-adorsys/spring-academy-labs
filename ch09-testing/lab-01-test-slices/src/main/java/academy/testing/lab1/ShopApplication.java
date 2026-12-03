package academy.testing.lab1;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;
import org.springframework.scheduling.annotation.EnableScheduling;

/**
 * TODO 1: Every @WebMvcTest in this project fails to start, complaining about JPA. The application itself runs
 *         fine. Look at what this class carries besides @SpringBootApplication: test slices use this class as
 *         their configuration too.
 */
@SpringBootApplication
@EnableJpaRepositories(basePackageClasses = ShopApplication.class)
@EnableScheduling
public class ShopApplication {
    public static void main(String[] args) {
        SpringApplication.run(ShopApplication.class, args);
    }
}
