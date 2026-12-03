package academy.testing.lab2;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Order;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;

/**
 * Runs after all integration tests (see junit-platform.properties) and checks how many application contexts they
 * needed. Run the whole module, not this class alone.
 *
 * Today the four integration test classes start four contexts. Make them share ONE, without deleting tests or weakening their
 * assertions:
 *   TODO 1: no test class may throw the shared context away.
 *   TODO 2: every class must ask for the same set of mocked beans (hint: an abstract base class or a
 *           meta-annotation holding @SpringBootTest and the @MockitoBean fields).
 *   TODO 3: every class must use the same properties (hint: a property all tests can share belongs in one place,
 *           for example the "test" profile, src/test/resources/application-test.properties).
 */
@Order(Integer.MAX_VALUE)
class ZzContextBudgetTest {

    @Test
    @DisplayName("TODO 1: no test class closes the shared context")
    void noContextClosed() {
        assertThat(ContextCounter.closed()).as("contexts closed during the test run").isZero();
    }

    @Test
    @DisplayName("TODO 2 + 3: the integration tests share a single application context")
    void oneContext() {
        assertThat(ContextCounter.started()).as("application contexts started").isEqualTo(1);
    }
}
