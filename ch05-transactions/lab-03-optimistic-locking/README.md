# Chapter 5, Lab 3: Optimistic locking and retries

**Time:** about 30 minutes. **Run:** `mvn -pl ch05-transactions/lab-03-optimistic-locking test`

An inventory service reserves stock. Ten buyers hit the last ten keyboards at once, and the stock ends up
above zero: some reservations overwrote each other. This is a *lost update*.

## TODO 1: detect the conflict (`Product`)

`concurrentUpdateIsDetected` runs two overlapping transactions by hand. Today the second commit silently
overwrites the first. Add optimistic locking so the second commit is rejected.
Then turn on `spring.jpa.show-sql` and look at the `UPDATE` statement.

## TODO 2: retry the loser (`InventoryService.reserve`)

With TODO 1 done, the parallel test no longer loses updates, but now some buyers get an
`OptimisticLockingFailureException`. Make `reserve` retry up to `MAX_ATTEMPTS` times. Each attempt must
run in a new transaction, using the `TransactionTemplate` that's already injected.

<details><summary>Hint</summary>

Put the loop around `transactionTemplate.executeWithoutResult(...)`, not inside it.
Catch only `OptimisticLockingFailureException`.
</details>

## Stretch

- Solve the same problem with a pessimistic lock instead: `@Lock(LockModeType.PESSIMISTIC_WRITE)` on a repository
  query. What SQL does it run? When would you prefer it over `@Version`?
- Could one atomic `UPDATE product SET stock = stock - ? WHERE id = ? AND stock >= ?` replace both? What do you give up?
- Which isolation level would have prevented the lost update on its own, and what would it cost?
