package academy.testing.lab2;

import org.junit.jupiter.api.Order;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.bean.override.mockito.MockitoBean;

import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.mockito.ArgumentMatchers.anyLong;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.BDDMockito.given;

@Order(2)
@SpringBootTest
class DeclinedPaymentTests {

    @Autowired CheckoutService checkout;
    @MockitoBean PaymentGateway payments;

    @Test
    void declinedPaymentSendsNoMail() {
        given(payments.charge(anyString(), anyLong())).willReturn(false);
        // The real Mailer throws if it is ever called, so this also proves no mail goes out.
        org.assertj.core.api.Assertions.assertThat(checkout.checkout("o-2", "bob@shop.test", 500)).isFalse();
    }

    @Test
    void gatewayErrorsReachTheCaller() {
        given(payments.charge(anyString(), anyLong())).willThrow(new IllegalStateException("timeout"));
        assertThatThrownBy(() -> checkout.checkout("o-3", "bob@shop.test", 500)).hasMessage("timeout");
    }
}
