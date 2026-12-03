# Chapter 8, Lab 2: Business metrics with Micrometer

**Time:** about 25 minutes. **Run:** `mvn -pl ch08-actuator/lab-02-custom-metrics test`

Boot already records JVM, HTTP and pool metrics. The business wants its own: orders per channel, and how long
the payment provider takes, with failures visible. You add them with Micrometer, which works like SLF4J for
metrics: you record to a `MeterRegistry`, and a registry implementation exports to Prometheus, OTLP, Datadog...

The test needs no Spring: a `SimpleMeterRegistry` keeps everything in memory.

## TODO 1: a counter with a tag

One counter name, `orders.placed`, with a `channel` tag. Dashboards can then show the total, or split it per
channel, from the same meter.

## TODO 2: a timer with an outcome

Time the call to the gateway and tag the result. Failures belong in the same timer with another tag value,
so the error rate is `declined / (success + declined)`.

<details><summary>Hint</summary>

```java
Timer.Sample sample = Timer.start(registry);
try { ...; sample.stop(registry.timer("payment.authorize", "outcome", "success")); }
catch (PaymentDeclinedException e) { sample.stop(registry.timer("payment.authorize", "outcome", "declined")); throw e; }
```
</details>

## TODO 3: cardinality

Every distinct combination of tag values is a separate time series in the backend. What does a customer id as
a tag do with a million customers?

## Stretch

- Run the app and open `/actuator/metrics/orders.placed?tag=channel:web` after placing a few orders (add a
  small controller).
- Add `.publishPercentileHistogram()` to the timer. Why is that better than `.publishPercentiles(0.99)` when you
  run 12 instances?
- Rewrite TODO 2 with the Observation API (`Observation.createNotStarted(...).observe(...)`). What do you get on
  top of the timer?
