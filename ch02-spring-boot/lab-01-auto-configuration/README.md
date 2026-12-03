# Chapter 2, Lab 1: Write your own auto-configuration

**Time:** about 25 minutes. **Run:** `mvn -pl ch02-spring-boot/lab-01-auto-configuration test`

Your platform team ships an "audit starter": any service that adds it should get an `AuditClient` with
zero configuration. The first version, in `academy.boot.lab1.audit`, has three problems. Fix them in
`AuditAutoConfiguration` (and one new resource file).

`AuditAutoConfigurationTest` uses an `ApplicationContextRunner`: it loads just the auto-configuration, in
milliseconds, with whatever user configuration and properties each test adds. This is how Boot tests its own
auto-configurations.

## TODO 1: back off when the application has its own bean

An application that declares its own `AuditClient` currently ends up with two of them. The rule for every
auto-configuration is "only fill the gaps". Which condition says that?

## TODO 2: an on/off switch

`audit.enabled=false` must turn the auto-configuration off; without the property it stays on.

## TODO 3: make Boot find it

`ShopApplication` scans `academy.boot.lab1.app` only, so it never sees the auto-configuration, and it shouldn't:
auto-configurations are not found by component scanning. Register the class so Boot loads it.

<details><summary>Hint</summary>

Boot reads auto-configuration class names, one per line, from
`META-INF/spring/org.springframework.boot.autoconfigure.AutoConfiguration.imports`.
</details>

## Stretch

- Run `ShopApplication` with `--debug` and find `AuditAutoConfiguration` in the condition evaluation report.
  What does it say when you set `audit.enabled=false`?
- Add `@ConditionalOnClass` so the auto-configuration only applies when some HTTP client class is present.
  Why must that condition use a class *name* (string) in some cases?
- Why does Boot apply auto-configurations *after* your own bean definitions? What would break otherwise?
