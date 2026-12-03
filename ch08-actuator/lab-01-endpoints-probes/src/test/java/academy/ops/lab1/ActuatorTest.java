package academy.ops.lab1;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.actuate.observability.AutoConfigureObservability;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.HttpStatus;
import org.springframework.test.web.servlet.assertj.MockMvcTester;

import static org.assertj.core.api.Assertions.assertThat;

@SpringBootTest
@AutoConfigureMockMvc
@AutoConfigureObservability          // tests disable metrics export by default; we want /actuator/prometheus
class ActuatorTest {

    @Autowired MockMvcTester mvc;
    @Autowired PaymentGatewayClient gateway;

    @AfterEach
    void reset() {
        gateway.setReachable(true);
    }

    @Test
    @DisplayName("health and prometheus are reachable (guard: passes now, must keep passing)")
    void essentialsExposed() {
        assertThat(mvc.get().uri("/actuator/health")).hasStatus(HttpStatus.OK);
        assertThat(mvc.get().uri("/actuator/prometheus")).hasStatus(HttpStatus.OK);
    }

    @Test
    @DisplayName("TODO 1: env, configprops, beans and threaddump are not exposed")
    void sensitiveEndpointsHidden() {
        for (String endpoint : new String[] {"env", "configprops", "beans", "threaddump"}) {
            assertThat(mvc.get().uri("/actuator/" + endpoint)).as(endpoint).hasStatus(HttpStatus.NOT_FOUND);
        }
    }

    @Test
    @DisplayName("TODO 2: when the payment gateway is down, readiness fails (503)")
    void gatewayDownMeansNotReady() {
        gateway.setReachable(false);
        assertThat(mvc.get().uri("/actuator/health/readiness")).hasStatus(HttpStatus.SERVICE_UNAVAILABLE);
    }

    @Test
    @DisplayName("TODO 2: ... but liveness stays up, so the platform doesn't restart the app")
    void gatewayDownStillLive() {
        gateway.setReachable(false);
        assertThat(mvc.get().uri("/actuator/health/liveness")).hasStatus(HttpStatus.OK);
        assertThat(mvc.get().uri("/actuator/health/readiness")).hasStatus(HttpStatus.SERVICE_UNAVAILABLE);
    }

    @Test
    @DisplayName("TODO 3: /actuator/info shows the application name and team")
    void infoShowsApp() {
        assertThat(mvc.get().uri("/actuator/info"))
                .hasStatus(HttpStatus.OK)
                .bodyJson()
                .hasPathSatisfying("$.app.name", v -> v.assertThat().isEqualTo("shop"))
                .hasPathSatisfying("$.app.team", v -> v.assertThat().isEqualTo("checkout"));
    }
}
