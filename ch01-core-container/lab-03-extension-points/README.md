# Chapter 1, Lab 3: Container extension points

**Time:** about 35 minutes. **Run:** `mvn -pl ch01-core-container/lab-03-extension-points test`

`@Transactional`, `@Async`, `@Cacheable` and `@Value` aren't magic. They are implemented with two extension
points you can write yourself. In this lab you do.

## TODO 1: your own proxy (`LogCallsPostProcessor`)

Make every bean annotated `@LogCalls` record its method calls in `CallLog`, as `greet(Ana)`. Do it in a
`BeanPostProcessor` that returns a JDK dynamic proxy instead of the original bean.

## TODO 2: lazy reports (`LazyReportsPostProcessor`)

Report beans are expensive. Make every bean in the `reports` package lazy, without touching the report
classes, by changing their bean definitions in a `BeanFactoryPostProcessor`.

<details><summary>Hints</summary>

- TODO 1: `Proxy.newProxyInstance(classLoader, ClassUtils.getAllInterfaces(bean), handler)`. Unwrap `InvocationTargetException`.
- TODO 2: loop over `getBeanDefinitionNames()`, check `getBeanClassName()`, call `setLazyInit(true)`.
</details>

## Think about it

- Add a class that injects `FriendlyGreeter` (the concrete class) and start the app. What fails, and how does Spring Boot avoid this for `@Transactional`?
- Why is `CallLog` injected through an `ObjectProvider`? Inject it directly and look for "is not eligible for getting processed by all BeanPostProcessors" in the log.
- Your proxy logs `greet(...)`. If `greet` called another method of the same bean, would that be logged? You've met this before in AOP and transactions.
