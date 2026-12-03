package academy.aop.lab3;

import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.List;

@Service
public class PriceService {

    private final PriceBackend backend;

    public PriceService(PriceBackend backend) {
        this.backend = backend;
    }

    @Cacheable("prices")
    public BigDecimal price(String sku) {
        return backend.lookup(sku);
    }

    /**
     * TODO 1: Each sku in a basket must be looked up at most once, ever (that's what the cache is for).
     *         Today every basket goes to the backend for every item. Why does price()'s @Cacheable not apply here?
     *         Fix the design, not the test.
     */
    public BigDecimal basketTotal(List<String> skus) {
        return skus.stream().map(this::price).reduce(BigDecimal.ZERO, BigDecimal::add);
    }

    /**
     * TODO 2: Calling this through the proxy throws a NullPointerException, and nothing is cached.
     *         Read the startup log (set logging.level.org.springframework.aop=INFO) and explain both symptoms.
     */
    @Cacheable("labels")
    public final String label(String sku) {
        return backend.label(sku);
    }
}
