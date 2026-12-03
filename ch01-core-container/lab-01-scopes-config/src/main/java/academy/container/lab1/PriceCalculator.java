package academy.container.lab1;

public class PriceCalculator {

    private final ExchangeRates rates;

    public PriceCalculator(ExchangeRates rates) {
        this.rates = rates;
    }

    public ExchangeRates rates() {
        return rates;
    }
}
