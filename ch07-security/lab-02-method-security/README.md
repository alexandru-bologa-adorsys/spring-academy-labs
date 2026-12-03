# Chapter 7, Lab 2: Method security and ownership

**Time:** about 25 minutes. **Run:** `mvn -pl ch07-security/lab-02-method-security test`

URL rules only say who may call an endpoint. The rules that matter most, like "only admins pay out" and "you may
only see your own invoices", belong on the domain operations, whoever calls them. That's method security, and
it's a proxy like `@Transactional`.

## TODO 1: the ignored `@PreAuthorize`

`payout()` carries `@PreAuthorize("hasRole('ADMIN')")`, and anyone can call it. Spring Boot doesn't switch method
security on for you.

## TODO 2: object-level authorization

Users must only read their own invoices; admins may read all. The check needs the invoice, so it can't run
before the method. Which annotation runs after the method and can see its return value?

<details><summary>Hint</summary>

`@PostAuthorize("returnObject.owner == authentication.name or hasRole('ADMIN')")`. For queries returning many
rows, filtering by owner *in the query* is better than `@PostFilter`.
</details>

## TODO 3: the advice that ate the 403

With TODO 1 and 2 done, the service throws `AccessDeniedException`, but over HTTP the client gets a 500. The
catch-all `@ExceptionHandler(Exception.class)` sees the exception first. Let security exceptions through to
Spring Security.

## Stretch

- What happens to side effects in a method protected only by `@PostAuthorize`?
- Write the ownership rule as a bean method: `@PreAuthorize("@invoiceAccess.canRead(#id, authentication)")`.
  When is that better than `@PostAuthorize`?
- Would a URL rule like `/invoices/{id}` with a path-variable check be enough? What about other callers of
  `InvoiceService`, such as a batch job?
