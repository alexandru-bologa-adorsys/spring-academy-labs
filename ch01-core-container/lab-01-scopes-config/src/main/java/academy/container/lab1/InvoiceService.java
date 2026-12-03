package academy.container.lab1;

public class InvoiceService {

    private final ExchangeRates rates;

    public InvoiceService(ExchangeRates rates) {
        this.rates = rates;
    }

    public ExchangeRates rates() {
        return rates;
    }
}
