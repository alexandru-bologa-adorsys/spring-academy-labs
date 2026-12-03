package academy.tx.lab3;

import jakarta.persistence.*;

@Entity
public class Product {

    @Id
    @GeneratedValue
    private Long id;

    private String sku;

    private int stock;

    // SOLUTION 1: Hibernate now runs "UPDATE product SET stock=?, version=? WHERE id=? AND version=?".
    // If another transaction bumped the version first, 0 rows match and Spring throws
    // ObjectOptimisticLockingFailureException (an OptimisticLockingFailureException).
    @Version
    private long version;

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
