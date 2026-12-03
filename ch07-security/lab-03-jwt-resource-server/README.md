# Chapter 7, Lab 3: A JWT resource server

**Time:** about 35 minutes. **Run:** `mvn -pl ch07-security/lab-03-jwt-resource-server test`

The orders API accepts access tokens from the shop's identity provider. `DevJwtKeys` stands in for the provider:
it signs tokens with a key created at startup, and the tests use it to send real, signed JWTs. Everything else is
the standard Spring Security resource server.

Paste a token from a failing test into [jwt.io](https://jwt.io) (it is a throw-away test key) to see its claims.

## TODO 1: require a scope

Change the GET rule so it needs the `orders.read` scope. What authority name does Spring create for a scope?

## TODO 2: roles from a custom claim

Provide a `JwtAuthenticationConverter` that produces both the `SCOPE_...` authorities (as now) and `ROLE_...`
authorities from the `roles` claim, and make the resource server use it.

<details><summary>Hint</summary>

`JwtGrantedAuthoritiesConverter` does one claim with one prefix. Create two (the default one for scopes, and one
with `setAuthoritiesClaimName("roles")` and `setAuthorityPrefix("ROLE_")`), and combine their results in
`setJwtGrantedAuthoritiesConverter(jwt -> ...)`.
</details>

## TODO 3: validate audience and issuer

A signature check alone accepts any token the provider ever signed, also tokens meant for other APIs. Add
validators to the `JwtDecoder`: the issuer, and an audience check.

<details><summary>Hint</summary>

`JwtValidators.createDefaultWithIssuer(...)` plus a `JwtClaimValidator<List<String>>` on `"aud"`, combined in a
`DelegatingOAuth2TokenValidator`, set with `decoder.setJwtValidator(...)`.
</details>

## Stretch

- In a real service you would set `spring.security.oauth2.resourceserver.jwt.issuer-uri` and (Boot 3.x)
  `...jwt.audiences`. What does Boot do with each of them?
- Why can't you revoke a JWT? What would you change if you had to?
- Test the same rules with `SecurityMockMvcRequestPostProcessors.jwt()` instead of real tokens. What does that
  skip, and when is that fine?
