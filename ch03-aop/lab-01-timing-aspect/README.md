# Chapter 3, Lab 1: Write a timing aspect

**Time:** about 25 minutes. **Run:** `mvn -pl ch03-aop/lab-01-timing-aspect test`

`@Transactional`, `@Cacheable` and `@PreAuthorize` are all aspects. In this lab you write one yourself: a
`@Timed` annotation that records how long a method takes and whether it failed. The annotation, the recorder and
the services exist; the aspect is empty.

## TODO 1: an `@Around` advice

Select methods annotated with `@Timed`, measure the call, and record `"SimpleClassName.method"` with outcome
`"ok"`. Look at what `getTarget()`, `getThis()` and `getSignature().getDeclaringType()` give you.

## TODO 2: don't change behaviour

An aspect must be invisible to callers: return exactly what the method returned, and rethrow exactly what it threw
(recording `"error"` first). A classic bug is an `@Around` that returns `null` or wraps checked exceptions.

## TODO 3: class-level annotation

`@Timed` on `ReportService` should time all its public methods. One pointcut expression can cover both cases.

<details><summary>Hint</summary>

`@annotation(...)` matches the method's annotations; `@within(...)` matches the annotations of the class that
declares the method. Combine them with `||`.
</details>

## Stretch

- Add a method to `PricingService` that calls `this.quote(...)`. Is the inner call timed? Explain using the proxy.
- Bind the annotation to an advice parameter (`@annotation(timed)`) and add a `name` attribute to `@Timed`.
- Which would you choose in production: this aspect, or Micrometer's `@Observed`? What does the latter give you?
