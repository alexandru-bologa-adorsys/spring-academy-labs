package academy.data.lab1;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

@Service
@Transactional(readOnly = true)
public class OrderReportService {

    private final PurchaseOrderRepository orders;

    public OrderReportService(PurchaseOrderRepository orders) {
        this.orders = orders;
    }

    /**
     * TODO 1: For 20 orders this runs 41 SQL statements: 1 for the orders, then one per order for its customer and
     *         one per order for its lines. Load everything the summary needs in at most 2 statements.
     */
    public List<OrderSummary> summaries() {
        return orders.findAll(Sort.by("id")).stream().map(OrderSummary::of).toList();
    }

    /**
     * TODO 2: Same problem, one page at a time. A join fetch of a collection can't be paginated in SQL: this project
     *         sets hibernate.query.fail_on_pagination_over_collection_fetch=true, so trying it throws.
     *         Load a page of 5 summaries in at most 4 statements (the count query included).
     */
    public Page<OrderSummary> page(int page, int size) {
        return orders.findAll(PageRequest.of(page, size, Sort.by("id"))).map(OrderSummary::of);
    }

    /**
     * TODO 3: Totals per customer, sorted by name. This loads every order and every line as entities just to add
     *         up numbers. Let the database do it: one statement, and no entities loaded at all.
     */
    public List<CustomerTotal> totalsPerCustomer() {
        Map<String, BigDecimal> totals = new TreeMap<>();
        for (PurchaseOrder o : orders.findAll()) {
            totals.merge(o.getCustomer().getName(), o.total(), BigDecimal::add);
        }
        return totals.entrySet().stream().map(e -> new CustomerTotal(e.getKey(), e.getValue())).toList();
    }
}
