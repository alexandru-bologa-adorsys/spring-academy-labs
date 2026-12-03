package academy.web.lab1;

import org.springframework.web.bind.annotation.RestControllerAdvice;

/**
 * One place that turns exceptions into RFC 9457 Problem Details (application/problem+json).
 *
 * TODO 2: OrderNotFoundException -> 404, title "Order not found", detail = the exception message, and an extra
 *         property "orderId".
 *
 * TODO 3: Spring MVC's own errors (invalid body, unreadable JSON, ...) must use the same format.
 *         For validation errors, add a property "errors": a map from field name to message,
 *         e.g. {"customerId": "must not be blank"}.
 *         Hint: extend ResponseEntityExceptionHandler and override handleMethodArgumentNotValid.
 */
@RestControllerAdvice
public class ApiErrors {
}
