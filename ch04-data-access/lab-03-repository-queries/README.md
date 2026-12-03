# Chapter 4, Lab 3: Bulk updates, dynamic search and paging

**Time:** about 35 minutes. **Run:** `mvn -pl ch04-data-access/lab-03-repository-queries test`

The catalog service has three problems that come from treating Spring Data repositories as magic.

## TODO 1: a bulk update and a stale persistence context

`raisePrices` runs a JPQL `update` and then reads the products again. The database has the new prices, but the
method returns the old ones. A bulk update goes straight to the database and bypasses the persistence context,
which still holds the products loaded earlier, and returns those instances.

<details><summary>Hint</summary>

`@Modifying` has two attributes for exactly this: `flushAutomatically` and `clearAutomatically`.
</details>

## TODO 2: a search where every filter is optional

A derived query method has a fixed `where` clause, and `category = null` matches nothing. Writing one method per
combination doesn't scale. Build the query dynamically with the Criteria API through Spring Data
**Specifications** (`JpaSpecificationExecutor`), adding a predicate only for each field that is set.

## TODO 3: paging done properly

Let the database page and count: pass a `Pageable` to the repository. Cap the size at `MAX_PAGE_SIZE`, and sort
by price descending when the caller didn't ask for a sort.

## Stretch

- Why did the original `PageImpl` report the wrong total? What does a real page query run (count query)?
- When is `Slice` better than `Page`?
- Replace the Specification with Querydsl or a `@Query` with `(:category is null or p.category = :category)`.
  Which would you maintain more happily, and which is kinder to the database's query planner?
