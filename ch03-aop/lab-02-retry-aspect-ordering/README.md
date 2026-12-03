# Chapter 3, Lab 2: A retry aspect and advice ordering

**Time:** about 30 minutes. **Run:** `mvn -pl ch03-aop/lab-02-retry-aspect-ordering test`

`BookingService.book` inserts a booking row and then confirms the seat with a flaky external system. It is both
`@Retry` (our own aspect) and `@Transactional`. When the seat map times out once and the retry succeeds, there
are **two** booking rows. Two aspects wrap the same method, and they wrap it in the wrong order.

Turn on `logging.level.org.springframework.jdbc.support.JdbcTransactionManager=DEBUG` and count how many
transactions you see for one call before you change anything.

## TODO 1: put the retry outside the transaction

Draw the two layers around `book()`. If the transaction is outside, every retry runs in the same transaction, and
the first attempt's insert is never rolled back. Make the retry the outer advice.

<details><summary>Hint</summary>

The transaction advisor has `Ordered.LOWEST_PRECEDENCE`, and so does an aspect without `@Order`. A lower order
value means higher precedence, which means *outer*.
</details>

## TODO 2: retry only what can succeed next time

## TODO 3: honour `maxAttempts`

## Stretch

- Why is it a bad idea to put the retry loop *inside* a `@Transactional` method instead? (Compare with
  Chapter 5, Lab 3.)
- `@Transactional` also has an order: `@EnableTransactionManagement(order = ...)`. When would you change it?
- Add a delay with jitter between attempts. Where does the delay belong, inside or outside the transaction?
