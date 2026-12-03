package academy.boot.lab3;

import com.fasterxml.jackson.databind.Module;
import com.fasterxml.jackson.databind.module.SimpleModule;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

/**
 * Solution (TODO 1): declare a Jackson Module bean. JacksonAutoConfiguration still builds the ObjectMapper
 * (with JavaTimeModule, FAIL_ON_UNKNOWN_PROPERTIES off, ISO dates, spring.jackson.* properties) and registers
 * every Module bean in it. A Jackson2ObjectMapperBuilderCustomizer or a @JsonComponent on MoneySerializer
 * would work as well.
 */
@Configuration
public class JacksonConfig {

    @Bean
    Module moneyModule() {
        return new SimpleModule("money").addSerializer(Money.class, new MoneySerializer());
    }
}
