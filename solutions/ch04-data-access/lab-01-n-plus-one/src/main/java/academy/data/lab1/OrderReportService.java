package academy.data.lab1;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

/**
 * Solution.
 * TODO 1: one query with an entity graph.
 * TODO 2: the page query stays plain (count + page). @BatchSize on PurchaseOrder.lines and on Customer turn the
 *         lazy loads into one "where id in (...)" query each: 4 statements for any page size up to the batch size.
 * TODO 3: a projection query.
 */
@Service
@Transactional(readOnly = true)
public class OrderReportService {

    private final PurchaseOrderRepository orders;

    public OrderReportService(PurchaseOrderRepository orders) {
        this.orders = orders;
    }

    public List<OrderSummary> summaries() {
        return orders.findAllWithCustomerAndLines(Sort.by("id")).stream().map(OrderSummary::of).toList();
    }

    public Page<OrderSummary> page(int page, int size) {
        return orders.findAll(PageRequest.of(page, size, Sort.by("id"))).map(OrderSummary::of);
    }

    public List<CustomerTotal> totalsPerCustomer() {
        return orders.totalsPerCustomer();
    }
}
