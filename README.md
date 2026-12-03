# Spring Advanced Academy: labs

Focused labs for the Spring Advanced Academy course. Each lab is a tiny Spring Boot 3 app (Java 21) that
shows one realistic problem. The code compiles, but some tests fail. Fill the `TODO` gaps until every test
is green, and make sure you can explain why your fix works.

| Chapter | Lab | Problem you fix |
|---------|-----|-----------------|
| 1. Core container | [lab-01-scopes-config](ch01-core-container/lab-01-scopes-config/README.md) | Customers share a cart; a "singleton" is created three times |
| | [lab-02-injection](ch01-core-container/lab-02-injection/README.md) | The wrong notifier is injected; alerts go out in the wrong order; an optional bean |
| | [lab-03-extension-points](ch01-core-container/lab-03-extension-points/README.md) | Build your own proxying BeanPostProcessor and a BeanFactoryPostProcessor |
| 2. Spring Boot | [lab-01-auto-configuration](ch02-spring-boot/lab-01-auto-configuration/README.md) | Write an auto-configuration that backs off and can be switched off |
| | [lab-02-typed-properties](ch02-spring-boot/lab-02-typed-properties/README.md) | Bad settings start the app anyway; replace `@Value` with validated `@ConfigurationProperties` |
| | [lab-03-json-mapping](ch02-spring-boot/lab-03-json-mapping/README.md) | A hand-made `ObjectMapper` breaks Boot's Jackson setup |
| 3. AOP | [lab-01-timing-aspect](ch03-aop/lab-01-timing-aspect/README.md) | Write an `@Around` timing aspect driven by an annotation |
| | [lab-02-retry-aspect-ordering](ch03-aop/lab-02-retry-aspect-ordering/README.md) | A retry aspect retries inside the transaction and on every error |
| | [lab-03-proxy-limits](ch03-aop/lab-03-proxy-limits/README.md) | Caching silently ignored: self-invocation, final methods, JDK proxies |
| 4. Data access | [lab-01-n-plus-one](ch04-data-access/lab-01-n-plus-one/README.md) | A report runs hundreds of queries; fetch plans and projections |
| | [lab-02-entity-lifecycle](ch04-data-access/lab-02-entity-lifecycle/README.md) | Lazy loading outside a transaction, `save` with assigned ids, broken `equals` |
| | [lab-03-repository-queries](ch04-data-access/lab-03-repository-queries/README.md) | Stale bulk updates, dynamic filters with Specifications, safe paging |
| 5. Transactions | [lab-01-rollback](ch05-transactions/lab-01-rollback/README.md) | Money appears from nowhere; a `@Transactional` method is ignored |
| | [lab-02-propagation-events](ch05-transactions/lab-02-propagation-events/README.md) | The audit trail vanishes; declined customers get a confirmation email |
| | [lab-03-optimistic-locking](ch05-transactions/lab-03-optimistic-locking/README.md) | Concurrent buyers oversell stock |
| 6. Web | [lab-01-errors-validation](ch06-web/lab-01-errors-validation/README.md) | Validation and errors as RFC 9457 problem details |
| | [lab-02-filters-interceptors](ch06-web/lab-02-filters-interceptors/README.md) | Correlation ids, an interceptor in the wrong phase, CORS |
| | [lab-03-rest-client](ch06-web/lab-03-rest-client/README.md) | A `RestClient` that handles 404 and partner outages |
| 7. Security | [lab-01-url-rules](ch07-security/lab-01-url-rules/README.md) | URL rules in the wrong order, error pages and deny by default |
| | [lab-02-method-security](ch07-security/lab-02-method-security/README.md) | Customers can read each other's orders |
| | [lab-03-jwt-resource-server](ch07-security/lab-03-jwt-resource-server/README.md) | JWT scopes and roles, issuer and audience checks |
| 8. Actuator | [lab-01-endpoints-probes](ch08-actuator/lab-01-endpoints-probes/README.md) | Expose the right endpoints, a custom health indicator, readiness groups |
| | [lab-02-custom-metrics](ch08-actuator/lab-02-custom-metrics/README.md) | Timers, counters and a tag that would explode cardinality |
| | [lab-03-observations](ch08-actuator/lab-03-observations/README.md) | One Observation for a metric and a trace span |
| 9. Testing | [lab-01-test-slices](ch09-testing/lab-01-test-slices/README.md) | Slice tests that load too much or too little |
| | [lab-02-context-caching](ch09-testing/lab-02-context-caching/README.md) | Four test classes start four application contexts |
| | [lab-03-time-tx-async](ch09-testing/lab-03-time-tx-async/README.md) | Testing expiry, after-commit listeners and `@Async` code |

## Running

In Codespaces everything is installed. Locally you need JDK 21 and Maven 3.9+.

```bash
mvn -pl ch01-core-container/lab-01-scopes-config test   # one lab
mvn -fae test                                           # everything, keep going after failures
```

You can also run single tests from the editor's test explorer.

## For course maintainers

- `solutions/` mirrors the lab folders and holds only the changed files, with the explanation in comments.
  Before giving the repo to learners, move `solutions/` to a separate branch (or a private repo).
- `scripts/verify-solutions.sh` copies the repo to a temp folder, applies all solutions and runs every test.
  Run it after each change. On the untouched starter code, every test whose name starts with `TODO` must fail.
- Each lab has its own `.devcontainer/<id>/devcontainer.json`, so the course site can deep link straight to it:
  `https://codespaces.new/<owner>/<repo>?quickstart=1&devcontainer_path=.devcontainer/<id>/devcontainer.json`
