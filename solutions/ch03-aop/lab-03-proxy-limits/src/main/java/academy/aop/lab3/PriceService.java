package academy.aop.lab3;

import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.List;

/**
 * Solution.
 * TODO 1: this.price(...) was a self-invocation: it runs on the target object, never through the proxy, so the
 *         cache advice never ran. Now basketTotal calls PriceLookup, another bean, through its proxy.
 * TODO 2: a final method can't be overridden by the CGLIB subclass, so the call runs the proxy's own copy of the
 *         method, on the proxy instance, whose fields were never initialised (backend == null). Remove 'final'.
 */
@Service
public class PriceService {

    private final PriceBackend backend;
    private final PriceLookup lookup;

    public PriceService(PriceBackend backend, PriceLookup lookup) {
        this.backend = backend;
        this.lookup = lookup;
    }

    public BigDecimal price(String sku) {
        return lookup.price(sku);
    }

    public BigDecimal basketTotal(List<String> skus) {
        return skus.stream().map(lookup::price).reduce(BigDecimal.ZERO, BigDecimal::add);
    }

    @Cacheable("labels")
    public String label(String sku) {
        return backend.label(sku);
    }
}
