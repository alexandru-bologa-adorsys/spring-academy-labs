package academy.testing.lab3;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.transaction.TestTransaction;
import org.springframework.transaction.annotation.Transactional;

import static org.assertj.core.api.Assertions.assertThat;

@SpringBootTest
@Transactional
class SignupAuditTest {

    @Autowired
    SignupService signups;

    @Autowired
    MemberRepository members;

    @Autowired
    AuditLog audit;

    @Test
    @DisplayName("signup stores the member (guard: passes now, must keep passing)")
    void signupStoresMember() {
        signups.signup("bea@example.com");
        assertThat(members.findByEmail("bea@example.com")).isPresent();
    }

    /*
     * Solution (TODO 2): the test-managed transaction is rolled back after each test, and SignupService joins
     * it, so nothing ever commits and the AFTER_COMMIT listener never fires. Commit the test transaction
     * explicitly, then remove the committed data (we are outside any transaction now, so the repository call
     * runs in its own transaction and commits).
     * Alternative: drop @Transactional from this test and clean up in an @AfterEach.
     */
    @Test
    @DisplayName("TODO 2: a committed signup is written to the audit log")
    void committedSignupIsAudited() {
        signups.signup("cem@example.com");

        TestTransaction.flagForCommit();
        TestTransaction.end();

        assertThat(audit.entries()).contains("signed-up:cem@example.com");
        members.deleteAll(members.findByEmail("cem@example.com").stream().toList());
    }
}
