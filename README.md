# Spring Advanced Academy: labs

Focused labs for the Spring Advanced Academy course. Each lab is a tiny Spring Boot 3 app (Java 21) that
shows one realistic problem. The code compiles, but some tests fail. Fill the `TODO` gaps until every test
is green, and make sure you can explain why your fix works.

| Chapter | Lab | Problem you fix |
|---------|-----|-----------------|
| 1. Core container | [lab-01-scopes-config](ch01-core-container/lab-01-scopes-config/README.md) | Customers share a cart; a "singleton" is created three times |
| | [lab-02-injection](ch01-core-container/lab-02-injection/README.md) | The wrong notifier is injected; alerts go out in the wrong order; an optional bean |
| | [lab-03-extension-points](ch01-core-container/lab-03-extension-points/README.md) | Build your own proxying BeanPostProcessor and a BeanFactoryPostProcessor |
| 5. Transactions | [lab-01-rollback](ch05-transactions/lab-01-rollback/README.md) | Money appears from nowhere; a `@Transactional` method is ignored |
| | [lab-02-propagation-events](ch05-transactions/lab-02-propagation-events/README.md) | The audit trail vanishes; declined customers get a confirmation email |
| | [lab-03-optimistic-locking](ch05-transactions/lab-03-optimistic-locking/README.md) | Concurrent buyers oversell stock |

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
