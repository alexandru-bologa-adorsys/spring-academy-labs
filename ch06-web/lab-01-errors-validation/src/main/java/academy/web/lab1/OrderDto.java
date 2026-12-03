package academy.web.lab1;

import java.util.List;

public record OrderDto(long id, String customerId, List<NewOrder.Line> lines) {
}
