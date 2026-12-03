package academy.web.lab3;

/** The partner is down or overloaded. Callers may retry later or fall back to cached prices. */
public class PartnerUnavailableException extends RuntimeException {
    public PartnerUnavailableException(String message) {
        super(message);
    }
}
