package academy.ops.lab3;

import io.micrometer.observation.ObservationRegistry;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.math.RoundingMode;

/**
 * TODO 1: Observe quote() as an observation named "pricing.quote", with the basket's currency as a
 *         LOW-cardinality key value ("currency"). Boot turns observations into a timer (and, with tracing,
 *         into spans) automatically.
 *
 * TODO 2: Support wants the basket id on the trace. Add it as a HIGH-cardinality key value ("basket.id"),
 *         so it never becomes a metric tag.
 */
@Service
public class PricingService {

    private final RatesClient rates;
    private final ObservationRegistry observations;

    public PricingService(RatesClient rates, ObservationRegistry observations) {
        this.rates = rates;
        this.observations = observations;
    }

    public BigDecimal quote(Basket basket) {
        BigDecimal vat = rates.vatRate(basket.currency());
        return basket.net().multiply(BigDecimal.ONE.add(vat)).setScale(2, RoundingMode.HALF_UP);
    }
}
