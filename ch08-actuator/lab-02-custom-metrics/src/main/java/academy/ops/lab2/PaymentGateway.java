package academy.ops.lab2;

/** The payment provider. Slow, and sometimes declines. */
public interface PaymentGateway {
    void authorize(Order order);
}
