package academy.testing.lab1;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Optional;

@Service
@Transactional(readOnly = true)
public class CustomerService {

    private final CustomerRepository customers;

    public CustomerService(CustomerRepository customers) {
        this.customers = customers;
    }

    public Optional<CustomerDto> find(long id) {
        return customers.findById(id).map(c -> new CustomerDto(c.getId(), c.getEmail(), c.getName()));
    }
}
