# Chapter 9, Lab 2: One context for the whole suite

**Time:** about 25 minutes. **Run:** `mvn -pl ch09-testing/lab-02-context-caching test`

Starting an application context is the most expensive thing a Spring test does. The TestContext framework caches
contexts and reuses one whenever the configuration is identical, but every small difference between test classes
(another `@MockitoBean`, an extra property, a `@DirtiesContext`) is a cache miss and a new context.

This suite starts four contexts for four tiny test classes. `ZzContextBudgetTest` runs last and checks the
budget: one context, never closed. All other tests already pass; keep them passing.

Turn on `logging.level.org.springframework.test.context.cache=DEBUG` in a test properties file to see the cache
hits, misses and statistics.

## TODO 1: stop throwing the context away

Why is `@DirtiesContext` on `ApplicationStartsTests` unnecessary? What does it cost the classes that run after it?

## TODO 2: one set of mocks

`CheckoutTests` mocks two beans, `DeclinedPaymentTests` one, the others none. The set of bean overrides is part of the
cache key. Move `@SpringBootTest` and the `@MockitoBean` fields into one abstract base class that every integration test class extends.

<details><summary>Hint</summary>

`@MockitoBean` fields are found in superclasses too, and mocks are reset after each test, so sharing them is safe.
A class that needs a mock it doesn't use simply ignores it. Note that `DeclinedPaymentTests` relies on the real
`Mailer` throwing: with a mocked `Mailer`, assert with `verifyNoInteractions(mailer)` instead.
</details>

## TODO 3: one set of properties

`reports.page-size=50` on one class is another cache key. Put shared test settings in one place that every test class
uses.

## Stretch

- How many contexts does the cache hold at most by default, and what happens to the oldest?
- `@WebMvcTest` and `@DataJpaTest` classes have their own contexts. Is that a problem? How many slices of each
  kind would you aim for?
- Which settings legitimately need a separate context? How do you keep those few classes together?
