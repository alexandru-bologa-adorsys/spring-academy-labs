package academy.security.lab2;

import org.springframework.http.HttpStatus;
import org.springframework.http.ProblemDetail;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.security.core.AuthenticationException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.util.NoSuchElementException;

/**
 * Solution (TODO 3): a more specific handler for security exceptions rethrows them. The exception then leaves the
 * DispatcherServlet and reaches ExceptionTranslationFilter, which answers 403 (or 401 for anonymous users).
 * The most specific matching @ExceptionHandler wins, so the catch-all no longer sees them.
 */
@RestControllerAdvice
public class ApiErrors {

    @ExceptionHandler({AccessDeniedException.class, AuthenticationException.class})
    void securityExceptions(RuntimeException e) {
        throw e;
    }

    @ExceptionHandler(NoSuchElementException.class)
    ProblemDetail notFound(NoSuchElementException e) {
        return ProblemDetail.forStatusAndDetail(HttpStatus.NOT_FOUND, e.getMessage());
    }

    @ExceptionHandler(Exception.class)
    ProblemDetail unexpected(Exception e) {
        return ProblemDetail.forStatusAndDetail(HttpStatus.INTERNAL_SERVER_ERROR, "Something went wrong");
    }
}
