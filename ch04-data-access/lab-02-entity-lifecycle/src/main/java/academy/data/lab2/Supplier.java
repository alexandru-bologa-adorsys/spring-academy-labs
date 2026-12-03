package academy.data.lab2;

import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.Id;

/** Suppliers are imported from the ERP and keep the ERP's code as their id: it is assigned, not generated. */
@Entity
public class Supplier {

    public enum Status { PENDING, ACTIVE }

    @Id
    private String code;

    private String name;

    @Enumerated(EnumType.STRING)
    private Status status = Status.PENDING;

    protected Supplier() {
    }

    public Supplier(String code, String name) {
        this.code = code;
        this.name = name;
    }

    public void activate() { this.status = Status.ACTIVE; }

    public String getCode() { return code; }

    public Status getStatus() { return status; }
}
