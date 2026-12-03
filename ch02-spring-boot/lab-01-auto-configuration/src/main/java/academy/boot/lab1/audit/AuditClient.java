package academy.boot.lab1.audit;

import java.time.Duration;

/** The "library" class our shared starter provides: sends audit events to a central service. */
public class AuditClient {

    private final String endpoint;
    private final Duration timeout;

    public AuditClient(String endpoint, Duration timeout) {
        this.endpoint = endpoint;
        this.timeout = timeout;
    }

    public String endpoint() { return endpoint; }

    public Duration timeout() { return timeout; }

    public void record(String event) {
        // A real client would POST the event to the endpoint. Not needed for this lab.
    }
}
