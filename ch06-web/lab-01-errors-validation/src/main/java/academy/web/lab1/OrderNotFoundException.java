package academy.web.lab1;

public class OrderNotFoundException extends RuntimeException {

    private final long orderId;

    public OrderNotFoundException(long orderId) {
        super("Order " + orderId + " does not exist");
        this.orderId = orderId;
    }

    public long orderId() {
        return orderId;
    }
}
