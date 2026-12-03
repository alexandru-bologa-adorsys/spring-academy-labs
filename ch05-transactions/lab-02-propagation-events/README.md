# Chapter 5, Lab 2: Propagation and transactional events

**Time:** about 30 minutes. **Run:** `mvn -pl ch05-transactions/lab-02-propagation-events test`

`OrderService.placeOrder` audits the attempt, saves the order, publishes an `OrderPlacedEvent` and charges
the customer. Customers whose name starts with `broke` are declined, which rolls the order back.
`OrderService` is correct; the bugs are in its collaborators.

## TODO 1: the audit trail must survive (`AuditService`)

Compliance wants every attempt audited, including declined ones. Today the audit entry is rolled back
together with the order. Change only the annotation on `AuditService.record`.

## TODO 2: no email for declined orders (`OrderConfirmationListener`)

A declined customer still receives "Your order is confirmed". An email can't be rolled back.
Make the listener run only after the order transaction has committed.

## TODO 3: think, then verify

After TODO 2, the listener runs after the commit, and it still writes an audit entry.
Temporarily undo TODO 1 and run the tests again. Which test breaks, and why does no exception tell you?
Restore TODO 1 afterwards.

<details><summary>Hint</summary>

In the `AFTER_COMMIT` phase the old transaction's resources are still bound to the thread.
What does `REQUIRED` do when it finds them?
</details>

## Think about it

- `REQUIRES_NEW` suspends the outer transaction and takes a second connection from the pool.
  What happens with a pool of 10 connections and 10 concurrent requests?
- What would `NESTED` do here instead, and why doesn't JPA support it well?
- If the app crashes right after the commit, the email is never sent. How would you guarantee delivery? (Search: transactional outbox.)
