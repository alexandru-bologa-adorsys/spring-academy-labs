# Chapter 2, Lab 2: Typed, validated configuration

**Time:** about 25 minutes. **Run:** `mvn -pl ch02-spring-boot/lab-02-typed-properties test`

The payment client's settings are read with scattered `@Value` annotations, each repeating its own default.
A typo in a property name is only noticed in production, and nothing checks that the API key is set.
Replace that with one typed, validated `@ConfigurationProperties` record.

## TODO 1: bind `payments.*` into `PaymentProperties`

Make the record a `@ConfigurationProperties` class and register it (either `@EnableConfigurationProperties`
or `@ConfigurationPropertiesScan`). Notice how `1500ms` becomes a `Duration`, the YAML list a `List`, and
`max-attempts` maps to `maxAttempts` (relaxed binding). Add the defaults listed in the class comment.

## TODO 2: fail fast

Missing `api-key` or a non-https `base-url` must stop the application at startup, with a clear message, instead
of failing on the first payment. Bean Validation on the record does it, once the class is `@Validated`.

## TODO 3: a profile

Create the configuration for an `eu` profile: it changes `base-url` to `https://eu.pay.example.com/v2` and
`currencies` to just `EUR`. Everything else must still come from `application.yml`.

<details><summary>Hint</summary>

A file named `application-eu.yml` next to `application.yml` is loaded on top of it when the `eu` profile is active.
Lists are replaced as a whole, not merged.
</details>

## Stretch

- Start the app with `--payments.timeout=5s` and with the environment variable `PAYMENTS_TIMEOUT=7s` at the same
  time. Which wins, and why?
- Add `spring-boot-configuration-processor` as an optional dependency and look at
  `target/classes/META-INF/spring-configuration-metadata.json`. What does your IDE do with it?
- Replace the `@Value` fields in `PaymentClient` with the record. What happens to the duplicated `2s` default?
