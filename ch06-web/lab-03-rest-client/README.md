# Chapter 6, Lab 3: A robust RestClient

**Time:** about 25 minutes. **Run:** `mvn -pl ch06-web/lab-03-rest-client test`

Our shop asks a partner for prices. The client works on the happy path in production, but it isn't testable, it
treats "no price" as a crash, and partner outages surface as random Spring exceptions.

The test is a `@RestClientTest` slice: `MockRestServiceServer` hooks into Boot's `RestClient.Builder`, so the
client never touches the network, and the test checks exactly which URLs were called.

## TODO 1: use Boot's builder

`RestClient.create(...)` makes a client with default settings that knows nothing about the application.
Build it from the injected `RestClient.Builder` instead. Then run the test: it no longer tries to reach the
real partner.

## TODO 2: a 404 is an answer

Use `onStatus(...)` on the response spec, or `exchange(...)`, to turn a 404 into `Optional.empty()`.

## TODO 3: map server errors to a domain exception

<details><summary>Hint</summary>

`.onStatus(HttpStatusCode::is5xxServerError, (request, response) -> { throw new PartnerUnavailableException(...); })`
The handler receives the response, so you can include `response.getStatusCode()` in the message.
</details>

## Stretch

- Set connect and read timeouts (Boot: `spring.http.client.*` properties in 3.4+, or a
  `ClientHttpRequestFactory`). Why should every outbound client have them?
- Rewrite the client as an HTTP interface (`@GetExchange("/quotes/{sku}")`) backed by the same `RestClient`.
- Where would you add retries for a 503, and what makes a retry safe here?
