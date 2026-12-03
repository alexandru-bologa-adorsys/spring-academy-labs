package academy.container.lab1;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

/**
 * SOLUTION 2: with proxyBeanMethods = false ("lite mode") the class is not CGLIB-proxied, so
 * exchangeRates() is a plain Java call that runs "new ExchangeRates()" again. Declare the
 * dependency as a method parameter instead: the container then injects the one bean.
 * Boot uses lite mode everywhere because it avoids a CGLIB subclass per configuration class
 * (faster startup, less memory, works in GraalVM native images) and makes dependencies explicit.
 */
@Configuration(proxyBeanMethods = false)
public class PricingConfig {

    @Bean
    public ExchangeRates exchangeRates() {
        return new ExchangeRates();
    }

    @Bean
    public PriceCalculator priceCalculator(ExchangeRates exchangeRates) {
        return new PriceCalculator(exchangeRates);
    }

    @Bean
    public InvoiceService invoiceService(ExchangeRates exchangeRates) {
        return new InvoiceService(exchangeRates);
    }
}
