package academy.testing.lab2;

import org.junit.jupiter.api.Order;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.bean.override.mockito.MockitoBean;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.ArgumentMatchers.anyLong;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.BDDMockito.given;
import static org.mockito.Mockito.verify;

@Order(1)
@SpringBootTest
class CheckoutTests {

    @Autowired CheckoutService checkout;
    @MockitoBean PaymentGateway payments;
    @MockitoBean Mailer mailer;

    @Test
    void paidOrderSendsMail() {
        given(payments.charge(eq("o-1"), anyLong())).willReturn(true);
        assertThat(checkout.checkout("o-1", "ana@shop.test", 1999)).isTrue();
        verify(mailer).send(eq("ana@shop.test"), org.mockito.ArgumentMatchers.contains("o-1"));
    }
}
