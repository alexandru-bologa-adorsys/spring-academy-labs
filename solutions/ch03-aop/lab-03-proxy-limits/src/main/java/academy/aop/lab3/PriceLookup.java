package academy.aop.lab3;

import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;

/** Solution (TODO 1): the cached lookup lives in its own bean, so callers always go through its proxy. */
@Component
public class PriceLookup {

    private final PriceBackend backend;

    public PriceLookup(PriceBackend backend) {
        this.backend = backend;
    }

    @Cacheable("prices")
    public BigDecimal price(String sku) {
        return backend.lookup(sku);
    }
}
