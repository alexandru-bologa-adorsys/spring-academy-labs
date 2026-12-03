package academy.testing.lab2;

import org.junit.jupiter.api.Order;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.ArgumentMatchers.anyLong;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.BDDMockito.given;
import static org.mockito.Mockito.verify;

/** Solution (TODO 2): the mocks come from IntegrationTest. */
@Order(1)
class CheckoutTests extends IntegrationTest {

    @Autowired CheckoutService checkout;

    @Test
    void paidOrderSendsMail() {
        given(payments.charge(eq("o-1"), anyLong())).willReturn(true);
        assertThat(checkout.checkout("o-1", "ana@shop.test", 1999)).isTrue();
        verify(mailer).send(eq("ana@shop.test"), org.mockito.ArgumentMatchers.contains("o-1"));
    }
}
