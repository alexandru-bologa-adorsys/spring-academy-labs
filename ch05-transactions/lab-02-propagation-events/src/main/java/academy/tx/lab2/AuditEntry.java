package academy.tx.lab2;

import jakarta.persistence.*;

@Entity
public class AuditEntry {

    @Id
    @GeneratedValue
    private Long id;

    private String message;

    protected AuditEntry() {
    }

    public AuditEntry(String message) {
        this.message = message;
    }

    public String getMessage() {
        return message;
    }
}
