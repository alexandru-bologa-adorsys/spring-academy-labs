package academy.container.lab1;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import static org.assertj.core.api.Assertions.assertThat;

@SpringBootTest
class CheckoutServiceTest {

    @Autowired CheckoutService checkout;

    @Test
    @DisplayName("TODO 1: every checkout gets its own cart")
    void eachCheckoutGetsANewCart() {
        ShoppingCart anasCart = checkout.startCheckout();
        ShoppingCart dansCart = checkout.startCheckout();

        assertThat(anasCart).isNotSameAs(dansCart);
    }

    @Test
    @DisplayName("TODO 1: items never leak between customers")
    void itemsDoNotLeak() {
        ShoppingCart anasCart = checkout.startCheckout();
        anasCart.add("keyboard");

        ShoppingCart dansCart = checkout.startCheckout();

        assertThat(dansCart.items()).isEmpty();
    }
}
