package academy.ops.lab3;

import io.micrometer.common.KeyValue;
import io.micrometer.observation.Observation;
import io.micrometer.observation.ObservationHandler;
import org.springframework.boot.test.context.TestComponent;

/**
 * A test-only ObservationHandler: it sees every observation that stops, like a tracer would, and remembers the
 * high-cardinality basket.id of the last pricing.quote observation. Boot registers ObservationHandler beans.
 */
@TestComponent
public class PricingObservationProbe implements ObservationHandler<Observation.Context> {

    private static volatile String lastBasketId;

    public static String lastBasketId() {
        return lastBasketId;
    }

    @Override
    public void onStop(Observation.Context context) {
        if ("pricing.quote".equals(context.getName())) {
            KeyValue id = context.getHighCardinalityKeyValue("basket.id");
            lastBasketId = id == null ? null : id.getValue();
        }
    }

    @Override
    public boolean supportsContext(Observation.Context context) {
        return true;
    }
}
