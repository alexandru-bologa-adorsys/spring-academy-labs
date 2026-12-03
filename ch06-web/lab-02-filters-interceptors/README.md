# Chapter 6, Lab 2: Filters, interceptors and CORS

**Time:** about 30 minutes. **Run:** `mvn -pl ch06-web/lab-02-filters-interceptors test`

Three pieces of request plumbing, each belonging to a different layer. The test runs a real Tomcat on a random
port, because the bugs here only show up with real HTTP: committed responses and browser CORS rules.

## TODO 1: a correlation-id filter

Implement `CorrelationIdFilter`. A servlet filter wraps the whole request, including Spring Security and
everything else, which is why this belongs in a filter and not in an interceptor or an aspect. Clean up the MDC in
a `finally` block: Tomcat reuses the thread for the next request.

## TODO 2: why the interceptor's header is lost

`HandlerNameInterceptor` sets a header in `postHandle`. For a `@RestController`, the body has already been
written by the message converter, and the response is committed by then. Headers set after the commit are
silently dropped. Move the logic to the callback that runs *before* the handler.

## TODO 3: CORS for the SPA

Configure CORS in `WebConfig` for `https://app.example.com` on `/api/**` (GET and PUT). The guard test checks that
other origins are still refused.

<details><summary>Hint</summary>

`addCorsMappings(CorsRegistry registry)` in the `WebMvcConfigurer`. A preflight is an `OPTIONS` request with
`Origin` and `Access-Control-Request-Method` headers; Spring answers it without calling your controller.
</details>

## Stretch

- Add Spring Security to this lab. What happens to the preflight, and what do you change? (Chapter 7)
- Your filter is a `@Component`. For which URLs does Boot register it, and how would you limit it to `/api/*`?
- Why `OncePerRequestFilter`? Make a controller throw and look at the error dispatch.
