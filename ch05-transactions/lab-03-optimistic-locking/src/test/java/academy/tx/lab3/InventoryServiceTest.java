package academy.tx.lab3;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.dao.OptimisticLockingFailureException;
import org.springframework.transaction.PlatformTransactionManager;
import org.springframework.transaction.TransactionDefinition;
import org.springframework.transaction.support.TransactionTemplate;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

@SpringBootTest
class InventoryServiceTest {

    @Autowired InventoryService inventory;
    @Autowired ProductRepository products;
    @Autowired PlatformTransactionManager txManager;

    long productId;

    @BeforeEach
    void setUp() {
        products.deleteAll();
        productId = products.save(new Product("KEYBOARD", 10)).getId();
    }

    @Test
    @DisplayName("TODO 1: a concurrent update is detected instead of silently lost")
    void concurrentUpdateIsDetected() {
        TransactionTemplate outer = new TransactionTemplate(txManager);
        TransactionTemplate inner = new TransactionTemplate(txManager);
        inner.setPropagationBehavior(TransactionDefinition.PROPAGATION_REQUIRES_NEW);

        assertThatThrownBy(() -> outer.executeWithoutResult(status -> {
            Product mine = products.findById(productId).orElseThrow();      // T1 reads stock = 10

            inner.executeWithoutResult(s -> products.findById(productId).orElseThrow().reserve(1));
            // T2 read 10, wrote 9 and committed while T1 was still running

            mine.reserve(1);                                                 // T1 still thinks 10 -> 9
        }))                                                                  // T1 commits here
                .as("T1's commit should be rejected because T2 changed the row after T1 read it")
                .isInstanceOf(OptimisticLockingFailureException.class);

        assertThat(products.findById(productId).orElseThrow().getStock()).isEqualTo(9);
    }

    @Test
    @DisplayName("Reserving more than the stock fails straight away")
    void overselling() {
        assertThatThrownBy(() -> inventory.reserve(productId, 11))
                .isInstanceOf(IllegalStateException.class);
        assertThat(products.findById(productId).orElseThrow().getStock()).isEqualTo(10);
    }

    @Test
    @DisplayName("TODO 2: 10 parallel buyers each get one item, and the stock ends at exactly 0")
    void parallelReservationsAllSucceed() throws Exception {
        ExecutorService pool = Executors.newFixedThreadPool(5);
        try {
            List<Future<?>> results = new ArrayList<>();
            for (int i = 0; i < 10; i++) {
                results.add(pool.submit(() -> inventory.reserve(productId, 1)));
            }
            List<Throwable> failures = new ArrayList<>();
            for (Future<?> result : results) {
                try {
                    result.get();
                } catch (Exception e) {
                    failures.add(e.getCause());
                }
            }

            assertThat(failures).as("reservations that failed").isEmpty();
            assertThat(products.findById(productId).orElseThrow().getStock())
                    .as("stock left (anything above 0 means updates were lost)")
                    .isZero();
        } finally {
            pool.shutdownNow();
        }
    }
}
