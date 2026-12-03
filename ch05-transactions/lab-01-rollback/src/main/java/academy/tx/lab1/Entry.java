package academy.tx.lab1;

import jakarta.persistence.*;

@Entity
public class Entry {

    @Id
    @GeneratedValue
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    private Account account;

    private long amountCents;

    private String description;

    protected Entry() {
    }

    Entry(Account account, long amountCents, String description) {
        this.account = account;
        this.amountCents = amountCents;
        this.description = description;
    }

    public String describe() {
        return "%+d %s".formatted(amountCents, description);
    }
}
