package academy.tx.lab1;

/**
 * A business exception. It is checked on purpose: the caller must decide what to do about it.
 * Do not change it into a RuntimeException to make the tests pass; fix the transaction instead.
 */
public class InsufficientFundsException extends Exception {

    public InsufficientFundsException(String owner, long requestedCents, long availableCents) {
        super("%s cannot pay %d, only %d available".formatted(owner, requestedCents, availableCents));
    }
}
