package academy.aop.lab1;

import org.springframework.stereotype.Service;

import java.math.BigDecimal;

@Service
public class PricingService {

    @Timed
    public BigDecimal quote(String sku) {
        return switch (sku) {
            case "KB-1" -> new BigDecimal("49.90");
            case "MS-2" -> new BigDecimal("19.90");
            default -> throw new IllegalArgumentException("Unknown sku " + sku);
        };
    }

    public BigDecimal vatRate() {          // not timed
        return new BigDecimal("0.19");
    }
}
