package academy.aop.lab3;

import org.springframework.stereotype.Component;

import java.math.BigDecimal;
import java.util.concurrent.atomic.AtomicInteger;

/** The slow pricing system. Every call costs money, so we count them. */
@Component
public class PriceBackend {

    private final AtomicInteger lookups = new AtomicInteger();

    public BigDecimal lookup(String sku) {
        lookups.incrementAndGet();
        return new BigDecimal(sku.length() * 10);
    }

    public String label(String sku) {
        lookups.incrementAndGet();
        return "Product " + sku;
    }

    public int lookups() {
        return lookups.get();
    }

    public void reset() {
        lookups.set(0);
    }
}
