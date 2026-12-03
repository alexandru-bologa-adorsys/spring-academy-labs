package academy.testing.lab1;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;
import org.springframework.dao.DataIntegrityViolationException;

import static org.assertj.core.api.Assertions.assertThatThrownBy;

@DataJpaTest
class CustomerRepositoryTest {

    @Autowired CustomerRepository customers;

    /**
     * TODO 3: The unique constraint on email works in production, but this test can't see it: nothing reaches the
     *         database before the test's transaction is rolled back. Fix the TEST (not the entity) so the database
     *         really checks the constraint.
     */
    @Test
    @DisplayName("TODO 3: a second customer with the same email is rejected by the database")
    void emailIsUnique() {
        customers.save(new Customer("ana@shop.test", "Ana"));

        assertThatThrownBy(() -> customers.save(new Customer("ana@shop.test", "Another Ana")))
                .isInstanceOf(DataIntegrityViolationException.class);
    }
}
