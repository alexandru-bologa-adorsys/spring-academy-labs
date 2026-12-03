package academy.tx.lab3;

import org.springframework.dao.OptimisticLockingFailureException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.support.TransactionTemplate;

import java.util.concurrent.ThreadLocalRandom;

@Service
public class InventoryService {

    static final int MAX_ATTEMPTS = 10;

    private final ProductRepository products;
    private final TransactionTemplate transactionTemplate;

    public InventoryService(ProductRepository products, TransactionTemplate transactionTemplate) {
        this.products = products;
        this.transactionTemplate = transactionTemplate;
    }

    /**
     * SOLUTION 2: the retry loop lives OUTSIDE the transaction. A failed optimistic check happens
     * at flush/commit time and marks the transaction rollback-only; its persistence context still
     * holds the stale entity, so retrying inside it can never succeed. Each executeWithoutResult()
     * call starts a fresh transaction that re-reads the current row. Had this method been
     * @Transactional, every loop iteration would join that one outer transaction and fail the same way.
     * The random back-off spreads competing retries apart so they stop colliding in lockstep.
     */
    public void reserve(long productId, int quantity) {
        for (int attempt = 1; ; attempt++) {
            try {
                transactionTemplate.executeWithoutResult(status -> reserveOnce(productId, quantity));
                return;
            } catch (OptimisticLockingFailureException e) {
                if (attempt >= MAX_ATTEMPTS) {
                    throw e;
                }
                backOff();
            }
        }
    }

    private static void backOff() {
        try {
            Thread.sleep(ThreadLocalRandom.current().nextInt(5, 30));
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }

    private void reserveOnce(long productId, int quantity) {
        Product product = products.findById(productId).orElseThrow();
        simulateSlowFraudCheck();
        product.reserve(quantity);
    }

    /** Widens the race window so that concurrent reservations really overlap. Leave it in. */
    private static void simulateSlowFraudCheck() {
        try {
            Thread.sleep(15);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }
}
