package academy.data.lab1;

import java.math.BigDecimal;

public record OrderSummary(long orderId, String customerName, int lineCount, BigDecimal total) {

    static OrderSummary of(PurchaseOrder o) {
        return new OrderSummary(o.getId(), o.getCustomer().getName(), o.getLines().size(), o.total());
    }
}
