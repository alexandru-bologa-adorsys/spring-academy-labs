# Chapter 5, Lab 1: Rollback rules and self-invocation

**Time:** about 25 minutes. **Run:** `mvn -pl ch05-transactions/lab-01-rollback test`

A small bank with two services. Both carry `@Transactional`, and both are broken.

## TODO 1: money from nowhere (`TransferService`)

Bob has 20.00 and tries to send Alice 500.00. The transfer throws `InsufficientFundsException`, as it should.
But Alice's balance went up anyway.

Fix it on the `transfer` method. Rules: don't catch the exception, don't reorder the deposit and withdrawal,
and keep `InsufficientFundsException` a checked exception.

<details><summary>Hint</summary>

Which exceptions make Spring roll back by default? Look at `DefaultTransactionAttribute.rollbackOn`.
</details>

## TODO 2: the annotation that does nothing (`StatementService`)

`buildStatement` is `@Transactional(readOnly = true)`, yet the test fails with
`LazyInitializationException: could not initialize proxy - no Session`.

1. Prove that no transaction is active inside `buildStatement`
   (`TransactionSynchronizationManager.isActualTransactionActive()`).
2. Explain why, then fix it.

<details><summary>Hint</summary>

Who calls `buildStatement`? Does that call go through the Spring proxy?
</details>

## Think about it

- The test classes are not `@Transactional`. What would happen to TODO 1's test if they were?
  Would it still catch the bug?
- `spring.jpa.open-in-view` is `false` here. In a web app it defaults to `true`. How would that have hidden the TODO 2 bug,
  and what does it cost you?
