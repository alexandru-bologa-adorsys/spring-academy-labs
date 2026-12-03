package academy.tx.lab3;

import org.springframework.dao.OptimisticLockingFailureException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.support.TransactionTemplate;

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
     * Reserves stock in one transaction. Under load, two callers can reserve the same item at the
     * same time; once TODO 1 is done, one of them fails with an OptimisticLockingFailureException.
     *
     * TODO 2: Make this method retry when it loses such a race, up to MAX_ATTEMPTS attempts in total.
     *  Rules:
     *  - Each attempt must run in a brand new transaction. Why can't you retry inside the
     *    transaction that just failed?
     *  - Keep using the programmatic TransactionTemplate; do not add @Transactional here.
     *    (Bonus question: what would happen if you did, and then retried in a loop inside it?)
     *  - Only retry on OptimisticLockingFailureException. An IllegalStateException
     *    (not enough stock) must reach the caller straight away.
     *  - Optional: wait a few random milliseconds between attempts (why does that help?).
     */
    public void reserve(long productId, int quantity) {
        transactionTemplate.executeWithoutResult(status -> reserveOnce(productId, quantity));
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
