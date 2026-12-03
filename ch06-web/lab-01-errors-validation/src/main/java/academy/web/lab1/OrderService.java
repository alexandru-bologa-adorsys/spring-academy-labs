package academy.web.lab1;

import org.springframework.stereotype.Service;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;

@Service
public class OrderService {

    private final Map<Long, OrderDto> orders = new ConcurrentHashMap<>();
    private final AtomicLong ids = new AtomicLong();

    public OrderDto place(NewOrder order) {
        OrderDto dto = new OrderDto(ids.incrementAndGet(), order.customerId(), order.lines());
        orders.put(dto.id(), dto);
        return dto;
    }

    public OrderDto find(long id) {
        OrderDto dto = orders.get(id);
        if (dto == null) {
            throw new OrderNotFoundException(id);
        }
        return dto;
    }
}
