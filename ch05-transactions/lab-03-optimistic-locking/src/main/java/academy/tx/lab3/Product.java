package academy.tx.lab3;

import jakarta.persistence.*;

@Entity
public class Product {

    @Id
    @GeneratedValue
    private Long id;

    private String sku;

    private int stock;

    // TODO 1: Run InventoryServiceTest#concurrentUpdateIsDetected. Two transactions read the same
    //  stock, both decrement it, and the second commit silently overwrites the first (a "lost update").
    //  Add optimistic locking to this entity so the second commit fails instead.
    //  - What SQL does Hibernate run for the UPDATE afterwards? (enable spring.jpa.show-sql)

    protected Product() {
    }

    public Product(String sku, int stock) {
        this.sku = sku;
        this.stock = stock;
    }

    public void reserve(int quantity) {
        if (quantity > stock) {
            throw new IllegalStateException("Only " + stock + " left of " + sku);
        }
        stock -= quantity;
    }

    public Long getId() {
        return id;
    }

    public int getStock() {
        return stock;
    }
}
