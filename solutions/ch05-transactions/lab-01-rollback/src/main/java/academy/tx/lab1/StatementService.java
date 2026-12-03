package academy.tx.lab1;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class StatementService {

    private final AccountRepository accounts;

    public StatementService(AccountRepository accounts) {
        this.accounts = accounts;
    }

    /**
     * Public entry point used by the rest of the application.
     *
     * SOLUTION 2: @Transactional works through a proxy around the bean. Callers outside the bean go
     * through the proxy; statementFor() calling buildStatement() is a plain "this." call on the
     * target object, so the proxy never sees it and no transaction starts. The repository call then
     * runs in its own short transaction, the session closes, and the lazy collection can't load.
     * Fix: put the boundary on the method that is called from outside. (Alternative: move
     * buildStatement() to another bean; avoid self-injection or AopContext unless you must.)
     */
    @Transactional(readOnly = true)
    public Statement statementFor(long accountId) {
        if (accountId <= 0) {
            throw new IllegalArgumentException("Invalid account id " + accountId);
        }
        return buildStatement(accountId);
    }

    private Statement buildStatement(long accountId) {
        Account account = accounts.findById(accountId).orElseThrow();
        List<String> lines = account.getEntries().stream()   // lazy collection is loaded here
                .map(Entry::describe)
                .toList();
        return new Statement(account.getOwner(), account.getBalanceCents(), lines);
    }
}
