package academy.tx.lab1;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

// Note: the test class is NOT @Transactional. Each service call commits or rolls back for real,
// exactly like in production. Ask yourself what would change if it were.
@SpringBootTest
class TransferServiceTest {

    @Autowired TransferService transfers;
    @Autowired AccountRepository accounts;

    long alice;
    long bob;

    @BeforeEach
    void setUp() {
        accounts.deleteAll();
        alice = accounts.save(new Account("Alice", 100_00)).getId();
        bob = accounts.save(new Account("Bob", 20_00)).getId();
    }

    @Test
    @DisplayName("A successful transfer moves the money")
    void successfulTransfer() throws Exception {
        transfers.transfer(alice, bob, 30_00);

        assertThat(balanceOf(alice)).isEqualTo(70_00);
        assertThat(balanceOf(bob)).isEqualTo(50_00);
    }

    @Test
    @DisplayName("the caller is still told about the failure (guard: passes now, must keep passing)")
    void failureIsReported() {
        assertThatThrownBy(() -> transfers.transfer(bob, alice, 500_00))
                .isInstanceOf(InsufficientFundsException.class);
    }

    @Test
    @DisplayName("TODO 1: a failed transfer leaves both balances untouched")
    void failedTransferIsAllOrNothing() {
        assertThatThrownBy(() -> transfers.transfer(bob, alice, 500_00))
                .isInstanceOf(InsufficientFundsException.class);

        assertThat(balanceOf(bob)).as("Bob's balance").isEqualTo(20_00);
        assertThat(balanceOf(alice)).as("Alice's balance (money must not appear from nowhere)").isEqualTo(100_00);
    }

    private long balanceOf(long id) {
        return accounts.findById(id).orElseThrow().getBalanceCents();
    }
}
