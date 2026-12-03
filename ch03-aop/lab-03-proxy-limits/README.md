# Chapter 3, Lab 3: Where proxies stop working

**Time:** about 25 minutes. **Run:** `mvn -pl ch03-aop/lab-03-proxy-limits test`

Caching, like transactions and method security, is applied by a proxy. Three pieces of code in this lab use
`@Cacheable` correctly as far as the annotation goes, and yet each one is broken by the way proxies work.

## TODO 1: self-invocation

`basketTotal` calls `this.price(...)`. Where does that call go? Fix it by changing the design: the cached lookup
should live in a bean that `PriceService` calls through its proxy.

## TODO 2: a final method

`label()` throws a `NullPointerException` when called through the proxy. Two questions before you fix it:
why isn't it intercepted, and why is `backend` null? (The proxy is a CGLIB subclass whose constructor never set
your fields.)

## TODO 3: JDK proxies and injecting a class

`JdkProxyTest` starts the beans with `spring.aop.proxy-target-class=false`. The proxy around `PdfReportService`
then only implements `ReportService`, and `ReportController` can't be given one. Fix the dependency.

<details><summary>Hint</summary>

Depend on the interface. It is also the better design: the controller doesn't care which report implementation
it gets.
</details>

## Stretch

- Print `prices.getClass()` and `AopUtils.isCglibProxy(prices)` in a test.
- Self-injection (`@Lazy PriceService self`) also fixes TODO 1. Why is it still considered a smell?
- Which of these three problems would AspectJ weaving (no proxies) avoid?
