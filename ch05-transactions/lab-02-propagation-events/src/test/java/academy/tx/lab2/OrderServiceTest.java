package academy.tx.lab2;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

@SpringBootTest
class OrderServiceTest {

    @Autowired OrderService orderService;
    @Autowired PurchaseOrderRepository orders;
    @Autowired AuditEntryRepository auditEntries;
    @Autowired Mailer mailer;

    @BeforeEach
    void setUp() {
        orders.deleteAll();
        auditEntries.deleteAll();
        mailer.clear();
    }

    @Test
    @DisplayName("A paid order is saved and confirmed exactly once")
    void happyPath() {
        PurchaseOrder order = orderService.placeOrder("alice", 42_00);

        assertThat(orders.findById(order.getId())).get().extracting(PurchaseOrder::isPaid).isEqualTo(true);
        assertThat(mailer.sent()).containsExactly("alice: Your order " + order.getId() + " is confirmed");
    }

    @Test
    @DisplayName("A declined payment leaves no order behind")
    void declinedPaymentRollsBackTheOrder() {
        assertThatThrownBy(() -> orderService.placeOrder("broke-bob", 42_00))
                .isInstanceOf(PaymentDeclinedException.class);

        assertThat(orders.count()).isZero();
    }

    @Test
    @DisplayName("TODO 1: a declined payment is still audited")
    void declinedPaymentIsAudited() {
        assertThatThrownBy(() -> orderService.placeOrder("broke-bob", 42_00))
                .isInstanceOf(PaymentDeclinedException.class);

        assertThat(auditMessages()).containsExactly("Order attempt by broke-bob");
    }

    @Test
    @DisplayName("TODO 2: a declined payment sends no confirmation email")
    void declinedPaymentSendsNoEmail() {
        assertThatThrownBy(() -> orderService.placeOrder("broke-bob", 42_00))
                .isInstanceOf(PaymentDeclinedException.class);

        assertThat(mailer.sent()).isEmpty();
    }

    @Test
    @DisplayName("the confirmation is audited too (guard: passes now, must keep passing)")
    void confirmationIsAudited() {
        PurchaseOrder order = orderService.placeOrder("alice", 42_00);

        assertThat(auditMessages()).containsExactlyInAnyOrder(
                "Order attempt by alice",
                "Confirmation sent for order " + order.getId());
    }

    private java.util.List<String> auditMessages() {
        return auditEntries.findAll().stream().map(AuditEntry::getMessage).toList();
    }
}
