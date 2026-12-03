package academy.ops.lab3;

import io.micrometer.observation.Observation;
import io.micrometer.observation.ObservationRegistry;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.math.RoundingMode;

/**
 * Solution.
 * TODO 1: one observation; Boot's DefaultMeterObservationHandler turns it into a timer "pricing.quote"
 *         with the low-cardinality key values as tags (and a long task timer "pricing.quote.active").
 * TODO 2: high-cardinality key values go to handlers such as tracing, never to metric tags.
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
        return Observation.createNotStarted("pricing.quote", observations)
                .lowCardinalityKeyValue("currency", basket.currency())
                .highCardinalityKeyValue("basket.id", basket.id())
                .observe(() -> {
                    BigDecimal vat = rates.vatRate(basket.currency());
                    return basket.net().multiply(BigDecimal.ONE.add(vat)).setScale(2, RoundingMode.HALF_UP);
                });
    }
}
