# Chapter 1, Lab 1: Scopes and configuration classes

**Time:** about 20 minutes. **Run:** `mvn -pl ch01-core-container/lab-01-scopes-config test`

## TODO 1: customers share a cart (`CheckoutService`)

`ShoppingCart` is prototype-scoped, yet every checkout gets the same cart, and Dan sees Ana's keyboard.
Make each `startCheckout()` call return a new cart from the container. Keep `ShoppingCart` a bean and
`CheckoutService` a singleton.

<details><summary>Hint</summary>

When does the container resolve a singleton's constructor arguments? How often?
Look at `ObjectProvider`.
</details>

## TODO 2: one bean, three instances (`PricingConfig`)

`ExchangeRates` is expensive and must exist once. The context has one, but `PriceCalculator` and
`InvoiceService` each built their own. Fix it while keeping `proxyBeanMethods = false`.

<details><summary>Hint</summary>

In lite mode, `exchangeRates()` is just a Java method call. How else can a `@Bean` method receive a dependency?
</details>

## Think about it

- Someone suggests `@Scope(value = "prototype", proxyMode = ScopedProxyMode.TARGET_CLASS)` on `ShoppingCart` instead. What would `startCheckout()` return then, and what would `cart.add("x"); cart.items()` give you?
- Prototype beans never get their `@PreDestroy` called. Why not, and who should clean them up?
- With `proxyBeanMethods = true`, what does Spring generate for `PricingConfig`, and why can't the class be `final`?
