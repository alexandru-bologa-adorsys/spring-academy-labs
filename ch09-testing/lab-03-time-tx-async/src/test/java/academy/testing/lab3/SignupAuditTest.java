package academy.testing.lab3;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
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

    // TODO 2: the service is right, the test is wrong. Why does the AFTER_COMMIT listener never run here?
    //         Fix the test (not AuditLog). Hint: org.springframework.test.context.transaction.TestTransaction.
    //         Clean up what you commit, so other tests don't see it.
    @Test
    @DisplayName("TODO 2: a committed signup is written to the audit log")
    void committedSignupIsAudited() {
        signups.signup("cem@example.com");
        assertThat(audit.entries()).contains("signed-up:cem@example.com");
    }
}
