package academy.web.lab2;

import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;

/**
 * Every request gets a correlation id, so all log lines of one request (and of the services it calls) can be
 * found together.
 *
 * TODO 1: Take the id from the X-Correlation-Id request header, or generate a random UUID if there is none.
 *         Put it in the logging MDC under MDC_KEY for the duration of the request, return it in the
 *         X-Correlation-Id response header, and make sure the MDC is cleaned up afterwards, whatever happens
 *         (threads are reused for the next request!).
 */
@Component
public class CorrelationIdFilter extends OncePerRequestFilter {

    public static final String HEADER = "X-Correlation-Id";
    public static final String MDC_KEY = "correlationId";

    @Override
    protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain chain)
            throws ServletException, IOException {
        chain.doFilter(request, response);
    }
}
