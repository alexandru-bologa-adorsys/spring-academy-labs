package academy.boot.lab3;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.module.SimpleModule;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

/**
 * Someone needed the Money serializer and "just created an ObjectMapper".
 *
 * TODO 1: This bean replaces the ObjectMapper Spring Boot would build, and with it every Boot default and every
 *         spring.jackson.* property: Java time support, lenient reading of unknown fields, and so on.
 *         Register the Money serializer in a way that ADDS to Boot's ObjectMapper instead of replacing it.
 *
 * TODO 2 and TODO 3 need no Java code: they are spring.jackson.* properties. They only take effect once
 *         Boot builds the ObjectMapper again.
 */
@Configuration
public class JacksonConfig {

    @Bean
    ObjectMapper objectMapper() {
        ObjectMapper mapper = new ObjectMapper();
        mapper.registerModule(new SimpleModule().addSerializer(Money.class, new MoneySerializer()));
        return mapper;
    }
}
