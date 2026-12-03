# Chapter 8, Lab 1: Safe endpoints, health and probes

**Time:** about 25 minutes. **Run:** `mvn -pl ch08-actuator/lab-01-endpoints-probes test`

The checkout service goes to Kubernetes next week. Its Actuator setup was made for a laptop: every endpoint is
exposed, the payment provider's state isn't reported anywhere, and `/actuator/info` is empty.

Start the app (`mvn -pl ch08-actuator/lab-01-endpoints-probes spring-boot:run`) and open
`http://localhost:8080/actuator` to see what is exposed before and after your changes.

## TODO 1: expose only what's needed

Replace `include=*` with the three endpoints the platform uses. Look at what `/actuator/env` and
`/actuator/heapdump` would give an attacker before you remove them.

## TODO 2: a health indicator in the right probe

Implement `PaymentGatewayHealthIndicator` and register it as a bean. Its name in the health output comes from the
bean name minus `HealthIndicator`. Then add it to the **readiness** group only: when the gateway is down this
instance can't serve checkouts, but restarting it won't help.

<details><summary>Hint</summary>

`management.endpoint.health.group.readiness.include=readinessState,paymentGateway`. Check `/actuator/health/liveness`
and `/actuator/health/readiness` separately.
</details>

## TODO 3: info

Make `info.app.*` appear in `/actuator/info`. One property switches on the contributor that reads `info.*`.

## Stretch

- Add `management.server.port=8081`. Which endpoints move, and why is that a good idea in a cluster?
- Set `management.endpoint.health.show-details=when-authorized`. Who counts as authorized without Spring Security?
- What should happen to readiness during graceful shutdown? Try it with `kill -TERM`.
