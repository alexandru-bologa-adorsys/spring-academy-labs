package academy.testing.lab2;

import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.context.bean.override.mockito.MockitoBean;

/**
 * Solution (TODO 2 + 3): every integration test extends this class, so they all have the same context
 * configuration: same classes, same "test" profile (one properties file), same mocked beans. One cache key,
 * one context for the whole suite.
 */
@SpringBootTest
@ActiveProfiles("test")
abstract class IntegrationTest {

    @MockitoBean protected PaymentGateway payments;
    @MockitoBean protected Mailer mailer;
}
