package academy.boot.lab3;

/** What clients send. Newer clients also send fields we don't know yet, such as "channel". */
public record NewOrder(String customerId, String sku, int quantity) {
}
