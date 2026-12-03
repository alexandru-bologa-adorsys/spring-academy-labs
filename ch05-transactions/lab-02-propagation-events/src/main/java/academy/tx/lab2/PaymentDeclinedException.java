package academy.tx.lab2;

public class PaymentDeclinedException extends RuntimeException {

    public PaymentDeclinedException(String customer) {
        super("Payment declined for " + customer);
    }
}
