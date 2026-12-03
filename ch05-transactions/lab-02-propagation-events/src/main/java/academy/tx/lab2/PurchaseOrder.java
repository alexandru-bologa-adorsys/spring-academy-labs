package academy.tx.lab2;

import jakarta.persistence.*;

@Entity
public class PurchaseOrder {

    @Id
    @GeneratedValue
    private Long id;

    private String customer;

    private long totalCents;

    private boolean paid;

    protected PurchaseOrder() {
    }

    public PurchaseOrder(String customer, long totalCents) {
        this.customer = customer;
        this.totalCents = totalCents;
    }

    public void markPaid() {
        this.paid = true;
    }

    public Long getId() {
        return id;
    }

    public String getCustomer() {
        return customer;
    }

    public long getTotalCents() {
        return totalCents;
    }

    public boolean isPaid() {
        return paid;
    }
}
