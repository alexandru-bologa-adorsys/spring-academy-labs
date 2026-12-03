package academy.boot.lab2;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.context.properties.ConfigurationPropertiesScan;

/** Solution (TODO 1): @ConfigurationPropertiesScan registers every @ConfigurationProperties class in this package. */
@SpringBootApplication
@ConfigurationPropertiesScan
public class Lab2Application {
    public static void main(String[] args) {
        SpringApplication.run(Lab2Application.class, args);
    }
}
