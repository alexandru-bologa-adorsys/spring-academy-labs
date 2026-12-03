package academy.testing.lab2;

import org.junit.jupiter.api.Order;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.mockito.ArgumentMatchers.anyLong;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.BDDMockito.given;
import static org.mockito.Mockito.verifyNoInteractions;

/** Solution (TODO 2): the Mailer is a mock now, so "no mail" is asserted explicitly. */
@Order(2)
class DeclinedPaymentTests extends IntegrationTest {

    @Autowired CheckoutService checkout;

    @Test
    void declinedPaymentSendsNoMail() {
        given(payments.charge(anyString(), anyLong())).willReturn(false);
        assertThat(checkout.checkout("o-2", "bob@shop.test", 500)).isFalse();
        verifyNoInteractions(mailer);
    }

    @Test
    void gatewayErrorsReachTheCaller() {
        given(payments.charge(anyString(), anyLong())).willThrow(new IllegalStateException("timeout"));
        assertThatThrownBy(() -> checkout.checkout("o-3", "bob@shop.test", 500)).hasMessage("timeout");
    }
}
