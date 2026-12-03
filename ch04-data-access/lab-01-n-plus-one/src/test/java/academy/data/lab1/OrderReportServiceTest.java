package academy.data.lab1;

import jakarta.persistence.EntityManagerFactory;
import org.hibernate.SessionFactory;
import org.hibernate.stat.Statistics;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.data.domain.Page;

import java.math.BigDecimal;
import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

@SpringBootTest
class OrderReportServiceTest {

    @Autowired OrderReportService reports;
    @Autowired PurchaseOrderRepository orders;
    @Autowired CustomerRepository customers;
    @Autowired EntityManagerFactory emf;

    Statistics stats;

    @BeforeEach
    void setUp() {
        orders.deleteAll();
        customers.deleteAll();
        List<Customer> people = customers.saveAll(List.of(new Customer("Ana"), new Customer("Bogdan"),
                new Customer("Carmen"), new Customer("Dan")));
        for (int i = 0; i < 20; i++) {
            orders.save(new PurchaseOrder(people.get(i % 4))
                    .addLine("KB-1", 1, "50.00")
                    .addLine("MS-2", 2, "10.00"));
        }
        stats = emf.unwrap(SessionFactory.class).getStatistics();
        stats.clear();
    }

    @Test
    @DisplayName("TODO 1: 20 summaries are loaded with at most 2 statements")
    void summariesWithoutNPlusOne() {
        List<OrderSummary> all = reports.summaries();

        assertThat(all).hasSize(20);
        assertThat(all.get(0).customerName()).isEqualTo("Ana");
        assertThat(all.get(0).lineCount()).isEqualTo(2);
        assertThat(all.get(0).total()).isEqualByComparingTo("70.00");
        assertThat(stats.getPrepareStatementCount()).as("SQL statements").isLessThanOrEqualTo(2);
    }

    @Test
    @DisplayName("TODO 2: a page of 5 summaries needs at most 4 statements")
    void pageWithoutNPlusOne() {
        Page<OrderSummary> page = reports.page(1, 5);

        assertThat(page.getTotalElements()).isEqualTo(20);
        assertThat(page.getContent()).hasSize(5);
        assertThat(page.getContent().get(0).customerName()).isEqualTo("Bogdan");
        assertThat(page.getContent()).allSatisfy(s -> assertThat(s.lineCount()).isEqualTo(2));
        assertThat(stats.getPrepareStatementCount()).as("SQL statements").isLessThanOrEqualTo(4);
    }

    @Test
    @DisplayName("TODO 3: totals per customer come from one query, without loading entities")
    void totalsAsProjection() {
        List<CustomerTotal> totals = reports.totalsPerCustomer();

        assertThat(totals).extracting(CustomerTotal::customerName).containsExactly("Ana", "Bogdan", "Carmen", "Dan");
        assertThat(totals.get(0).total()).isEqualByComparingTo(new BigDecimal("350.00"));
        assertThat(stats.getPrepareStatementCount()).as("SQL statements").isEqualTo(1);
        assertThat(stats.getEntityLoadCount()).as("entities loaded").isZero();
    }
}
