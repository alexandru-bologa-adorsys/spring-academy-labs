# Chapter 7, Lab 1: URL authorization rules

**Time:** about 25 minutes. **Run:** `mvn -pl ch07-security/lab-01-url-rules test`

The product API's `SecurityFilterChain` looks reasonable at a glance, and it is wrong in three ways. The rules
in the class comment say what it should do; the tests check them over real HTTP.

Uncomment `logging.level.org.springframework.security=TRACE` to see, for each request, which filter and which
rule made the decision.

## TODO 1: first match wins

`authorizeHttpRequests` rules are checked top to bottom, and the first matching rule decides. Reorder them so
specific rules come before general ones.

## TODO 2: deny by default

What happens today to an endpoint someone adds without a rule? Change the fallback so that forgetting a rule
closes the endpoint instead of opening it.

## TODO 3: don't hide errors behind 401

`GET /api/products/999` throws. The container forwards to `/error`, and since Spring Security 6 that error
dispatch goes through the authorization rules too. With deny-by-default, an anonymous caller gets a 401 and the
real problem is hidden.

<details><summary>Hint</summary>

Permit `/error`, or permit the error dispatcher type: `.dispatcherTypeMatchers(DispatcherType.ERROR).permitAll()`.
</details>

## Stretch

- Why is disabling CSRF acceptable here, and when would it not be?
- Replace `{noop}` with a `DelegatingPasswordEncoder` and bcrypt hashes.
- Add a second `SecurityFilterChain` for `/actuator/**` with its own rules. What decides which chain runs?
