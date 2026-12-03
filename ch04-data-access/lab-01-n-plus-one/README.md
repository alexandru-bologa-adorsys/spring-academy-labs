# Chapter 4, Lab 1: Hunt down N+1 queries

**Time:** about 35 minutes. **Run:** `mvn -pl ch04-data-access/lab-01-n-plus-one test`

The order report page is slow, and the DBA sends you a log with thousands of tiny `select`s. The code looks
innocent: `findAll()` and some getters. Every lazy association touched in a loop is one more query per row.

The tests count SQL statements with Hibernate's statistics, so you get a number instead of a feeling. Turn on
`spring.jpa.show-sql` and watch the queries before and after each fix.

## TODO 1: load the graph in one go

Add a repository method that fetches orders together with their customer and lines, and use it in `summaries()`.

<details><summary>Hint</summary>

`@EntityGraph(attributePaths = {"customer", "lines"})` on a repository method, or a JPQL `join fetch`.
Fetching a collection multiplies rows: check you still get 20 summaries, not 40.
</details>

## TODO 2: the same, with paging

A collection fetch and SQL paging don't mix (Hibernate would page in memory; here it's configured to throw).
Keep the page query plain and load the associations in batches instead.

<details><summary>Hint</summary>

`@BatchSize` on the association (or `hibernate.default_batch_fetch_size`) turns "one query per order" into
"one query per batch of orders". Which associations need it?
</details>

## TODO 3: don't load entities you only sum up

Write a JPQL query that returns `CustomerTotal` records directly (`select new ...`), grouped and sorted in SQL.

## Stretch

- `@EntityGraph` vs `join fetch` vs `@BatchSize`: when would you choose each?
- What would `spring.jpa.open-in-view=true` (Boot's default!) change about where these queries run?
- How would you catch an N+1 regression in CI for the real application?
