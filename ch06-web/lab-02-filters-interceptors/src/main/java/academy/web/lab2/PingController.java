package academy.web.lab2;

import org.slf4j.MDC;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
public class PingController {

    /** Returns the correlation id this request runs with, as seen by the logging MDC. */
    @GetMapping("/api/ping")
    public Map<String, String> ping() {
        return Map.of("correlationId", String.valueOf(MDC.get(CorrelationIdFilter.MDC_KEY)));
    }

    @PutMapping("/api/notes/{id}")
    public Map<String, String> saveNote(@PathVariable String id, @RequestBody Map<String, String> note) {
        return Map.of("id", id, "saved", "true");
    }
}
