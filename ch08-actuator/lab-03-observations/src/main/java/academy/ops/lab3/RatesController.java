package academy.ops.lab3;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

import java.math.BigDecimal;

/** Plays the "rates service". In real life this is another application; here it lives in the same one. */
@RestController
public class RatesController {

    @GetMapping("/internal/rates/{currency}")
    public BigDecimal vatRate(@PathVariable String currency) {
        return "RON".equals(currency) ? new BigDecimal("0.21") : new BigDecimal("0.19");
    }
}
