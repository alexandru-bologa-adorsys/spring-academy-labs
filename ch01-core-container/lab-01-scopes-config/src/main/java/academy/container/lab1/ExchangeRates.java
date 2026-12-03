package academy.container.lab1;

import java.util.Map;

/**
 * Pretend this is expensive: it downloads today's rates once at startup.
 * The application must hold exactly one instance.
 */
public class ExchangeRates {

    private final Map<String, Double> eurTo = Map.of("EUR", 1.0, "RON", 4.97, "USD", 1.08);

    public double convert(double eur, String currency) {
        return eur * eurTo.get(currency);
    }
}
