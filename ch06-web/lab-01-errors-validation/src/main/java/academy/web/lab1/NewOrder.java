package academy.web.lab1;

import java.util.List;

/**
 * The request body for POST /orders.
 * TODO 1: customerId must not be blank, there must be at least one line, and every line needs a non-blank sku
 *         and a quantity of at least 1.
 */
public record NewOrder(String customerId, List<Line> lines) {

    public record Line(String sku, int quantity) {
    }
}
