# Chapter 1, Lab 2: Resolving injection candidates

**Time:** about 25 minutes. **Run:** `mvn -pl ch01-core-container/lab-02-injection test`

Three `Notifier` beans: `sms` (marked `@Primary`), `email` and `push`.

## TODO 1: receipts go by SMS (`ReceiptService`)

Receipts must go by email. Keep `@Primary` on SMS and keep depending on the `Notifier` interface.
Bonus: try renaming the constructor parameter to `email` first. Why doesn't that work?

## TODO 2: alerts in the wrong order (`AlertService`)

Outage alerts must go push, then SMS, then email. Fix it without touching `AlertService`: the order belongs
to the notifiers, so every `List<Notifier>` in the app should get it.

## TODO 3: an optional dependency (`MarketingService`)

Some deployments have a `ChatNotifier` (think WhatsApp), most don't. Use the injected `ObjectProvider` to
pick the chat channel when it exists and the default notifier otherwise. Two test classes check both cases.

<details><summary>Hints</summary>

- TODO 1: which annotation narrows candidates before `@Primary` is considered?
- TODO 2: `@Order` or `Ordered`, on the beans.
- TODO 3: `getIfAvailable()`.
</details>

## Think about it

- Write down Spring's resolution steps for a single injection point: type, qualifiers, `@Primary`, `@Priority`, parameter name. In what order?
- `@Resource(name = "email")` and `@Inject @Named("email")` would also work for TODO 1. How does `@Resource` differ in how it resolves?
- How would you replace the string `"email"` with a custom qualifier annotation like `@Email`?
