package academy.security.lab2;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.security.test.context.support.WithMockUser;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

/** Calls the service directly: method security must protect it whoever the caller is, not just the controller. */
@SpringBootTest
class InvoiceServiceSecurityTest {

    @Autowired InvoiceService invoices;

    @Test
    @WithMockUser(username = "carol", roles = {"USER", "ADMIN"})
    @DisplayName("Admins can pay out (guard: passes now, must keep passing)")
    void adminPaysOut() {
        assertThat(invoices.payout(1)).isEqualTo("paid out invoice 1");
    }

    @Test
    @WithMockUser(username = "alice")
    @DisplayName("TODO 1: a normal user can't pay out")
    void userCannotPayOut() {
        assertThatThrownBy(() -> invoices.payout(1)).isInstanceOf(AccessDeniedException.class);
    }

    @Test
    @WithMockUser(username = "alice")
    @DisplayName("Users read their own invoice (guard: passes now, must keep passing)")
    void ownInvoice() {
        assertThat(invoices.get(1).owner()).isEqualTo("alice");
    }

    @Test
    @WithMockUser(username = "alice")
    @DisplayName("TODO 2: users can't read someone else's invoice")
    void othersInvoice() {
        assertThatThrownBy(() -> invoices.get(2)).isInstanceOf(AccessDeniedException.class);
    }

    @Test
    @WithMockUser(username = "carol", roles = {"USER", "ADMIN"})
    @DisplayName("Admins can read every invoice (guard: passes now, must keep passing)")
    void adminReadsAll() {
        assertThat(invoices.get(2).owner()).isEqualTo("bob");
    }
}
