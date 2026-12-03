# Chapter 9, Lab 3: Time, transactions and async in tests

**Time:** about 30 minutes. **Run:** `mvn -pl ch09-testing/lab-03-time-tx-async test`

Three classic reasons why a test can't check what the code does: the code reads the system clock, the test's own
transaction hides the commit, and the work happens on another thread. Each TODO test fails today. Guard tests
pass and must keep passing.

## TODO 1: control time (`TokenService`, `TokenServiceTest`)

Tokens live 15 minutes, but `TokenService` calls `Instant.now()`, so the expiry can't be tested. Inject a
`java.time.Clock`, use `Instant.now(clock)`, and add a `Clock` bean (`Clock.systemUTC()`) to the application. The
test already provides a `@Primary` clock that it can move forward.

<details><summary>Hint</summary>

Spring Boot refuses bean definition overriding, so a test bean with the same name as yours would break the
context. That is why the test's bean is called `testClock` and is marked `@Primary` instead.
</details>

## TODO 2: see what happens after commit (`SignupAuditTest`)

`AuditLog` listens with `@TransactionalEventListener(phase = AFTER_COMMIT)`. The test class is `@Transactional`,
so each test's transaction is rolled back and the listener never runs. Fix the test, not the listener.

<details><summary>Hint</summary>

`TestTransaction.flagForCommit()` then `TestTransaction.end()` commits the test-managed transaction. Clean up
what you committed afterwards. Removing `@Transactional` from the class and cleaning up in `@AfterEach` works too.
</details>

## TODO 3: wait for async work (`WelcomeMailTest`)

`WelcomeMailer.sendWelcome` is `@Async` and takes about 300 ms. Wait for the result with Awaitility
(`await().atMost(...).untilAsserted(...)`), not with `Thread.sleep`.

## Stretch

- Why does the AFTER_COMMIT listener in TODO 2 run on the test thread, but the mail in TODO 3 doesn't?
- How would you make `@Async` run synchronously in tests instead? What would you lose?
- Spring Framework's `TaskExecutor` can be swapped for a `SyncTaskExecutor` in a test configuration. When is that
  the better choice than Awaitility?
