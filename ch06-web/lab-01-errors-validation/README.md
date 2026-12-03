# Chapter 6, Lab 1: Validation and Problem Details

**Time:** about 30 minutes. **Run:** `mvn -pl ch06-web/lab-01-errors-validation test`

An order API accepts garbage, answers unknown orders with a 500, and every error looks different. Give it
validation and one consistent error format: RFC 9457 Problem Details.

The test is a `@WebMvcTest` slice with `MockMvcTester` (Spring 6.2): only the web layer is started, and requests
go through the real `DispatcherServlet` without a server.

## TODO 1: validate the request body

Add Bean Validation constraints to `NewOrder` (including its nested lines) and make the controller validate the
body. Which exception does Spring throw for an invalid `@RequestBody`, and what status does it map to?

## TODO 2: a domain exception as a Problem Detail

Map `OrderNotFoundException` in `ApiErrors` to a `ProblemDetail` with status 404, a title, the message as
detail, and an `orderId` property.

## TODO 3: Spring's own errors in the same format

Make `ApiErrors` extend `ResponseEntityExceptionHandler`. It already turns Spring MVC exceptions (unreadable JSON,
unsupported media type, ...) into Problem Details. Override `handleMethodArgumentNotValid` to add the
field errors.

<details><summary>Hint</summary>

`ex.getBody()` is already a `ProblemDetail`; `ex.getBindingResult().getFieldErrors()` gives field names and
messages. Return `handleExceptionInternal(ex, body, headers, status, request)`.
</details>

## Stretch

- Without `spring-boot-starter-validation` on the classpath, what would TODO 1's annotations do?
- Add `@RequestParam @Min(1) int page` to a list endpoint. Which exception is raised now (Spring 6.1+)?
- What does a client gain from a stable `type` URI per error kind?
