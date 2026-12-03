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
     * Solution (TODO 3): saveAndFlush sends the INSERTs to the database inside the test transaction, so the unique
     * constraint is checked. With sequence-generated ids, a plain save() only schedules the INSERT for the next
     * flush, which never came before the rollback.
     */
    @Test
    @DisplayName("TODO 3: a second customer with the same email is rejected by the database")
    void emailIsUnique() {
        customers.saveAndFlush(new Customer("ana@shop.test", "Ana"));

        assertThatThrownBy(() -> customers.saveAndFlush(new Customer("ana@shop.test", "Another Ana")))
                .isInstanceOf(DataIntegrityViolationException.class);
    }
}
