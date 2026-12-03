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
     * TODO 1: Run TransferServiceTest. When the payer cannot afford the transfer, the payee
     *  still ends up richer, so money is created out of thin air.
     *  - Why does the transaction commit even though this method threw?
     *  - Fix it on this method. Do not catch the exception, do not reorder the two calls,
     *    and do not turn InsufficientFundsException into a RuntimeException.
     */
    @Transactional
    public void transfer(long fromId, long toId, long amountCents) throws InsufficientFundsException {
        Account from = accounts.findById(fromId).orElseThrow();
        Account to = accounts.findById(toId).orElseThrow();

        // No save() calls needed: both accounts are managed entities, so Hibernate
        // flushes their changes when the transaction commits.
        to.deposit(amountCents, "Transfer from " + from.getOwner());
        from.withdraw(amountCents, "Transfer to " + to.getOwner());
    }
}
