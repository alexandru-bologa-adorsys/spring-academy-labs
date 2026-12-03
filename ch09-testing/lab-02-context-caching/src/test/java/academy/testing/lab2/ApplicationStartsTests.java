package academy.testing.lab2;

import org.junit.jupiter.api.Order;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.context.ApplicationContext;
import org.springframework.test.annotation.DirtiesContext;

import static org.assertj.core.api.Assertions.assertThat;

@Order(4)
@SpringBootTest
@DirtiesContext       // "to be safe"
class ApplicationStartsTests {

    @Autowired ApplicationContext context;

    @Test
    void contextLoads() {
        assertThat(context.getBean(CheckoutService.class)).isNotNull();
    }
}
