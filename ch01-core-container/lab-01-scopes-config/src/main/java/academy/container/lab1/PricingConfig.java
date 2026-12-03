package academy.container.lab1;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

/**
 * TODO 2: Run PricingConfigTest. The context holds one ExchangeRates bean, but the calculator and
 *  the invoice service each got a different, extra instance.
 *  - What does proxyBeanMethods = false change about the rates() calls below?
 *  - Fix it WITHOUT switching proxyBeanMethods back to true.
 *  - Why do Spring Boot's own auto-configuration classes all use proxyBeanMethods = false?
 */
@Configuration(proxyBeanMethods = false)
public class PricingConfig {

    @Bean
    public ExchangeRates exchangeRates() {
        return new ExchangeRates();
    }

    @Bean
    public PriceCalculator priceCalculator() {
        return new PriceCalculator(exchangeRates());
    }

    @Bean
    public InvoiceService invoiceService() {
        return new InvoiceService(exchangeRates());
    }
}
