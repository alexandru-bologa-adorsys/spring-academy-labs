package academy.data.lab3;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;

import java.math.BigDecimal;

@Entity
public class Product {

    @Id
    @GeneratedValue
    private Long id;

    private String name;
    private String category;
    private BigDecimal price;

    protected Product() {
    }

    public Product(String name, String category, String price) {
        this.name = name;
        this.category = category;
        this.price = new BigDecimal(price);
    }

    public Long getId() { return id; }

    public String getName() { return name; }

    public String getCategory() { return category; }

    public BigDecimal getPrice() { return price; }
}
