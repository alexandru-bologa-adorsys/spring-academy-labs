package academy.tx.lab1;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import static org.assertj.core.api.Assertions.assertThat;

@SpringBootTest
class StatementServiceTest {

    @Autowired StatementService statements;
    @Autowired TransferService transfers;
    @Autowired AccountRepository accounts;

    long alice;

    @BeforeEach
    void setUp() throws Exception {
        accounts.deleteAll();
        alice = accounts.save(new Account("Alice", 100_00)).getId();
        long bob = accounts.save(new Account("Bob", 0)).getId();
        transfers.transfer(alice, bob, 10_00);
        transfers.transfer(alice, bob, 5_00);
    }

    @Test
    @DisplayName("TODO 2: a statement lists the account's entries")
    void statementListsEntries() {
        Statement statement = statements.statementFor(alice);

        assertThat(statement.owner()).isEqualTo("Alice");
        assertThat(statement.balanceCents()).isEqualTo(85_00);
        assertThat(statement.lines()).containsExactly("-1000 Transfer to Bob", "-500 Transfer to Bob");
    }
}
