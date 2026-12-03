# Chapter 4, Lab 2: Entity lifecycle traps

**Time:** about 30 minutes. **Run:** `mvn -pl ch04-data-access/lab-02-entity-lifecycle test`

Three bugs, all caused by not knowing which state an entity is in: transient, managed, detached or removed.
None of them throws an exception; data is just silently wrong.

## TODO 1: dirty checking that never happens

`MemberService.changeEmail` loads a member, changes it, and expects the change to be saved. Where does the
persistence context end in this method?

## TODO 2: `save()` that returns a different object

Suppliers have an *assigned* id (the ERP code). For such an entity, Spring Data can't tell new from existing,
so `save()` calls `merge()`, which returns a managed **copy**. Turn on `show-sql` and look for the extra `select`.

<details><summary>Hint</summary>

Always continue with the object `save()` returns. (Stretch: implement `Persistable` or add a `@Version` field so
Spring Data knows the entity is new, and the extra `select` disappears.)
</details>

## TODO 3: equals and hashCode on an entity

Rewrite `Tag.equals`/`hashCode` so that a new tag is only equal to itself, the hash code never changes, and two
instances of the same row are equal.

<details><summary>Hint</summary>

A common pattern: equal if both ids are non-null and the same; `hashCode()` returns a constant per class
(`getClass().hashCode()`). Alternatively, use a natural business key that never changes.
</details>

## Stretch

- Why does Lombok's `@Data` (or a record) make a poor JPA entity?
- With `getClass()` in `equals`, what happens when one side is a Hibernate proxy?
- In TODO 1, would `spring.jpa.open-in-view=true` have "fixed" it? Why would that be the wrong fix?
