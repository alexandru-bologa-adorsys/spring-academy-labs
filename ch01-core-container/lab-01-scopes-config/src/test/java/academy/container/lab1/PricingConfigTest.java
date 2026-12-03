package academy.container.lab1;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.core.annotation.AnnotationUtils;
import org.springframework.context.annotation.Configuration;

import static org.assertj.core.api.Assertions.assertThat;

@SpringBootTest
class PricingConfigTest {

    @Autowired ExchangeRates rates;
    @Autowired PriceCalculator calculator;
    @Autowired InvoiceService invoices;

    @Test
    @DisplayName("TODO 2: everyone shares the one ExchangeRates bean")
    void singleInstance() {
        assertThat(calculator.rates()).isSameAs(rates);
        assertThat(invoices.rates()).isSameAs(rates);
    }

    @Test
    @DisplayName("PricingConfig stays in lite mode, proxyBeanMethods = false (guard: passes now, must keep passing)")
    void staysLite() {
        Configuration config = AnnotationUtils.findAnnotation(PricingConfig.class, Configuration.class);
        assertThat(config.proxyBeanMethods()).isFalse();
    }
}
