package academy.security.lab2;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class InvoiceController {

    private final InvoiceService invoices;

    public InvoiceController(InvoiceService invoices) {
        this.invoices = invoices;
    }

    @GetMapping("/invoices/{id}")
    public Invoice get(@PathVariable long id) {
        return invoices.get(id);
    }

    @PostMapping("/invoices/{id}/payout")
    public String payout(@PathVariable long id) {
        return invoices.payout(id);
    }
}
