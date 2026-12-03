package academy.container.lab1;

import org.springframework.beans.factory.ObjectProvider;
import org.springframework.stereotype.Service;

/**
 * SOLUTION 1: a singleton's dependencies are resolved exactly once, when the singleton is created.
 * Prototype scope means "new instance per request to the container", and this singleton only ever
 * made one request. Fix: inject a factory (ObjectProvider) and ask the container on every call.
 * Alternatives: an abstract @Lookup method (CGLIB overrides it to call getBean), or
 * @Scope(proxyMode = TARGET_CLASS) on ShoppingCart (a proxy that fetches a new target on EVERY
 * method call, which would be wrong here: add() and items() would hit different carts!).
 */
@Service
public class CheckoutService {

    private final ObjectProvider<ShoppingCart> carts;

    public CheckoutService(ObjectProvider<ShoppingCart> carts) {
        this.carts = carts;
    }

    public ShoppingCart startCheckout() {
        return carts.getObject();
    }
}
