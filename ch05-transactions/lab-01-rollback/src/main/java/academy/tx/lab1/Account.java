package academy.tx.lab1;

import jakarta.persistence.*;

import java.util.ArrayList;
import java.util.List;

@Entity
public class Account {

    @Id
    @GeneratedValue
    private Long id;

    private String owner;

    private long balanceCents;

    // LAZY is the default for @OneToMany: entries are loaded on first access,
    // which needs an open persistence context (in practice: a transaction).
    @OneToMany(mappedBy = "account", cascade = CascadeType.ALL, orphanRemoval = true)
    @OrderBy("id")
    private List<Entry> entries = new ArrayList<>();

    protected Account() {
    }

    public Account(String owner, long balanceCents) {
        this.owner = owner;
        this.balanceCents = balanceCents;
    }

    public void deposit(long amountCents, String description) {
        balanceCents += amountCents;
        entries.add(new Entry(this, amountCents, description));
    }

    public void withdraw(long amountCents, String description) throws InsufficientFundsException {
        if (amountCents > balanceCents) {
            throw new InsufficientFundsException(owner, amountCents, balanceCents);
        }
        balanceCents -= amountCents;
        entries.add(new Entry(this, -amountCents, description));
    }

    public Long getId() {
        return id;
    }

    public String getOwner() {
        return owner;
    }

    public long getBalanceCents() {
        return balanceCents;
    }

    public List<Entry> getEntries() {
        return entries;
    }
}
