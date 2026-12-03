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
     */
    public Statement statementFor(long accountId) {
        if (accountId <= 0) {
            throw new IllegalArgumentException("Invalid account id " + accountId);
        }
        return buildStatement(accountId);
    }

    /**
     * TODO 2: Run StatementServiceTest. It fails with a LazyInitializationException
     *  ("could not initialize proxy - no Session"), even though this method is @Transactional.
     *  - Prove to yourself that no transaction is active here (hint:
     *    TransactionSynchronizationManager.isActualTransactionActive()).
     *  - Explain why the annotation is ignored, then fix it.
     *  - Bonus: there are at least two valid fixes. Which one would you pick in a real codebase, and why?
     */
    @Transactional(readOnly = true)
    public Statement buildStatement(long accountId) {
        Account account = accounts.findById(accountId).orElseThrow();
        List<String> lines = account.getEntries().stream()   // lazy collection is loaded here
                .map(Entry::describe)
                .toList();
        return new Statement(account.getOwner(), account.getBalanceCents(), lines);
    }
}
