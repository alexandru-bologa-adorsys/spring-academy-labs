# Chapter 8, Lab 3: Observations: one instrumentation, many signals

**Time:** about 25 minutes. **Run:** `mvn -pl ch08-actuator/lab-03-observations test`

With the Observation API you instrument an operation once, and handlers turn it into a timer, a trace span and
log correlation. Spring instruments HTTP servers and clients this way; here you instrument your own code and fix a
client that escaped Boot's instrumentation.

## TODO 1: observe `quote()`

Wrap the body of `quote()` in an observation named `pricing.quote` with a low-cardinality `currency` key value.

<details><summary>Hint</summary>

`Observation.createNotStarted("pricing.quote", observations).lowCardinalityKeyValue("currency", ...).observe(() -> ...)`
</details>

## TODO 2: high-cardinality data

The basket id must reach traces, but as a metric tag it would create one time series per basket. Add it as a
high-cardinality key value. (The test uses a small `ObservationHandler` to check it arrives.)

## TODO 3: an instrumented client

`RestClient.create()` knows nothing about the application's `ObservationRegistry`. Use the `RestClient.Builder`
that Boot provides, and the calls appear in `http.client.requests`.

## Stretch

- Add `micrometer-tracing-bridge-otel` and look at the trace and span ids in the log lines. Does the call to the
  rates service carry a `traceparent` header?
- Replace TODO 1 with `@Observed`. What do you need on the classpath and in the properties, and which proxy
  limitation applies?
- Why does `http.client.requests` tag the URI *template* and not the expanded URI?
