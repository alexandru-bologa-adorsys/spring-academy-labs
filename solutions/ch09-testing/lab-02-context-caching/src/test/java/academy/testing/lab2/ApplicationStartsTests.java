package academy.testing.lab2;

import org.junit.jupiter.api.Order;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.ApplicationContext;

import static org.assertj.core.api.Assertions.assertThat;

/**
 * Solution (TODO 1): @DirtiesContext removed. The test doesn't change any shared state, so there is nothing to
 * clean up; the annotation only forced every later class to start a new context.
 */
@Order(4)
class ApplicationStartsTests extends IntegrationTest {

    @Autowired ApplicationContext context;

    @Test
    void contextLoads() {
        assertThat(context.getBean(CheckoutService.class)).isNotNull();
    }
}
