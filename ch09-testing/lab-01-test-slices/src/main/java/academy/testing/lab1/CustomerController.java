package academy.testing.lab1;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class CustomerController {

    private final CustomerService customers;

    public CustomerController(CustomerService customers) {
        this.customers = customers;
    }

    @GetMapping("/customers/{id}")
    public ResponseEntity<CustomerDto> get(@PathVariable long id) {
        return ResponseEntity.of(customers.find(id));
    }
}
