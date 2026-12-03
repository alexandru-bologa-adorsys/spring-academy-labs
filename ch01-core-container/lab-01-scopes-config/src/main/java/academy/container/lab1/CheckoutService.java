package academy.container.lab1;

import org.springframework.stereotype.Service;

/**
 * A singleton that hands out a fresh cart for each checkout.
 *
 * TODO 1: Run CheckoutServiceTest. Two customers end up sharing one cart, even though
 *  ShoppingCart is prototype-scoped.
 *  - How many times does the container ask for a ShoppingCart for this service, and when?
 *  - Fix it so that every startCheckout() call gets a new cart from the container.
 *    Keep ShoppingCart a Spring bean (no "new ShoppingCart()"), and keep CheckoutService a singleton.
 *  - Bonus: name two other ways to solve this. What does each one cost?
 */
@Service
public class CheckoutService {

    private final ShoppingCart cart;

    public CheckoutService(ShoppingCart cart) {
        this.cart = cart;
    }

    public ShoppingCart startCheckout() {
        return cart;
    }
}
