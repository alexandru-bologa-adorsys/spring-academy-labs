package academy.tx.lab1;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class TransferService {

    private final AccountRepository accounts;

    public TransferService(AccountRepository accounts) {
        this.accounts = accounts;
    }

    /**
     * Moves money from one account to another. Business rule: a transfer is all or nothing.
     *
     * SOLUTION 1: by default Spring only rolls back on RuntimeException and Error. A checked
     * exception is treated as an expected business outcome, so the transaction COMMITS and the
     * deposit that already happened is flushed. rollbackFor tells Spring to roll back for it too.
     */
    @Transactional(rollbackFor = InsufficientFundsException.class)
    public void transfer(long fromId, long toId, long amountCents) throws InsufficientFundsException {
        Account from = accounts.findById(fromId).orElseThrow();
        Account to = accounts.findById(toId).orElseThrow();

        // No save() calls needed: both accounts are managed entities, so Hibernate
        // flushes their changes when the transaction commits.
        to.deposit(amountCents, "Transfer from " + from.getOwner());
        from.withdraw(amountCents, "Transfer to " + to.getOwner());
    }
}
