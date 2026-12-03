package academy.data.lab1;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import org.hibernate.annotations.BatchSize;

// Solution (TODO 2): lazy customer proxies are initialised up to 50 at a time.
@BatchSize(size = 50)
@Entity
public class Customer {

    @Id
    @GeneratedValue
    private Long id;

    private String name;

    protected Customer() {
    }

    public Customer(String name) {
        this.name = name;
    }

    public Long getId() { return id; }

    public String getName() { return name; }
}
