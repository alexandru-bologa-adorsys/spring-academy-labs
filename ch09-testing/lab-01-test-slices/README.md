# Chapter 9, Lab 1: Test slices that start and tell the truth

**Time:** about 25 minutes. **Run:** `mvn -pl ch09-testing/lab-01-test-slices test`

Slices (`@WebMvcTest`, `@DataJpaTest`, ...) start only one layer of the application, so they are fast. But they
only work if the application is structured for them, and their shortcuts can make a test pass, or fail, for the
wrong reason. In this lab the gaps are in the main class and in the tests themselves.

## TODO 1: a main class that slices can use

Every slice uses `ShopApplication` as its configuration. Whatever is on it applies to every slice:
`@EnableJpaRepositories` drags JPA into the web slice, which has no `EntityManagerFactory`. Move area-specific
annotations to their own `@Configuration` classes (slices don't scan `@Configuration` classes), or drop them when
Boot already does the job.

## TODO 2: mock what the slice leaves out

`@WebMvcTest` doesn't create `@Service` beans. Add `@MockitoBean CustomerService` and stub `find(...)` with
`given(...).willReturn(...)` (BDDMockito) in each test.

## TODO 3: a test that never reaches the database

`save()` only puts the entity in the persistence context; the `INSERT` waits for a flush, which never happens
before the test's transaction is rolled back. Make the second save hit the database.

<details><summary>Hint</summary>

`saveAndFlush(...)`, or inject `TestEntityManager` and call `flush()`.
</details>

## Stretch

- Why would the TODO 3 test have "worked" with `@GeneratedValue(strategy = IDENTITY)`?
- `@DataJpaTest` replaced the DataSource with an embedded database. When is that a problem, and what does
  `@AutoConfigureTestDatabase(replace = NONE)` with Testcontainers give you?
- Add a test with `@WebMvcTest` that checks the 404 *body*. Which component decides what it looks like?
