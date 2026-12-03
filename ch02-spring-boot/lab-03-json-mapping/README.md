# Chapter 2, Lab 3: Customise Jackson without losing Boot's setup

**Time:** about 20 minutes. **Run:** `mvn -pl ch02-spring-boot/lab-03-json-mapping test`

The API must write money as `"12.50 EUR"`. Someone solved that by declaring their own `ObjectMapper` bean, and
since then dates fail to serialize, older clients break on new fields, and `spring.jackson.*` properties are
ignored. This is the "replace vs. customise" trap from the chapter: a bean of the same type makes the
auto-configuration back off completely.

## TODO 1: add to Boot's ObjectMapper instead of replacing it

Remove the hand-made `ObjectMapper` and register the `MoneySerializer` so that Boot's mapper picks it up.
There are at least three ways; pick one and be ready to say why.

<details><summary>Hint</summary>

Boot registers every Jackson `Module` bean in its mapper. It also applies every
`Jackson2ObjectMapperBuilderCustomizer` bean, and every `@JsonComponent`.
</details>

## TODO 2: leave out nulls

## TODO 3: snake_case names

Both are one property each in `application.properties`.

## Stretch

- Which Boot default made the "unknown fields" test pass after TODO 1? Look it up in the reference docs.
- What changes for this lab in Spring Boot 4, which uses Jackson 3 (`tools.jackson`) and a `JsonMapper`?
- Write a `@JsonTest` for `OrderView`. Is `JacksonConfig` loaded in that slice? Why, or why not?
