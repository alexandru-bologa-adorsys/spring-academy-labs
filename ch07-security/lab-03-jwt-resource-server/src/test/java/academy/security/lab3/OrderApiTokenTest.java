package academy.security.lab3;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.HttpStatus;
import org.springframework.security.oauth2.jose.jws.SignatureAlgorithm;
import org.springframework.security.oauth2.jwt.JwsHeader;
import org.springframework.security.oauth2.jwt.JwtClaimsSet;
import org.springframework.security.oauth2.jwt.JwtEncoder;
import org.springframework.security.oauth2.jwt.JwtEncoderParameters;
import org.springframework.test.web.servlet.assertj.MockMvcTester;

import java.time.Instant;
import java.util.List;
import java.util.function.Consumer;

import static org.assertj.core.api.Assertions.assertThat;

/** Sends real signed JWTs, so the whole resource-server pipeline runs: decoding, validation, authority mapping. */
@SpringBootTest
@AutoConfigureMockMvc
class OrderApiTokenTest {

    @Autowired MockMvcTester mvc;
    @Autowired JwtEncoder issuer;

    /** A valid token for orders-api with scope orders.read, changed by the given customizer. */
    private String token(Consumer<JwtClaimsSet.Builder> changes) {
        JwtClaimsSet.Builder claims = JwtClaimsSet.builder()
                .issuer(DevJwtKeys.ISSUER)
                .subject("alice")
                .audience(List.of("orders-api"))
                .issuedAt(Instant.now())
                .expiresAt(Instant.now().plusSeconds(300))
                .claim("scope", "orders.read");
        changes.accept(claims);
        JwsHeader header = JwsHeader.with(SignatureAlgorithm.RS256).build();
        return issuer.encode(JwtEncoderParameters.from(header, claims.build())).getTokenValue();
    }

    private String bearer(Consumer<JwtClaimsSet.Builder> changes) {
        return "Bearer " + token(changes);
    }

    @Test
    @DisplayName("A valid token with orders.read can list orders (guard: passes now, must keep passing)")
    void readWithScope() {
        assertThat(mvc.get().uri("/api/orders").header("Authorization", bearer(c -> {})))
                .hasStatus(HttpStatus.OK)
                .bodyJson().hasPathSatisfying("$[0].customer", v -> v.assertThat().isEqualTo("alice"));
    }

    @Test
    @DisplayName("No token, or an expired one, is 401 (guard: passes now, must keep passing)")
    void noOrExpiredToken() {
        assertThat(mvc.get().uri("/api/orders")).hasStatus(HttpStatus.UNAUTHORIZED);
        assertThat(mvc.get().uri("/api/orders").header("Authorization", bearer(c -> c
                .issuedAt(Instant.now().minusSeconds(3600)).expiresAt(Instant.now().minusSeconds(1800)))))
                .hasStatus(HttpStatus.UNAUTHORIZED);
    }

    @Test
    @DisplayName("TODO 1: a token without the orders.read scope can't list orders")
    void readNeedsScope() {
        assertThat(mvc.get().uri("/api/orders").header("Authorization", bearer(c -> c.claim("scope", "profile"))))
                .hasStatus(HttpStatus.FORBIDDEN);
    }

    @Test
    @DisplayName("TODO 2: a token with roles [ADMIN] can delete orders")
    void adminRoleFromClaim() {
        assertThat(mvc.delete().uri("/api/orders/1")
                .header("Authorization", bearer(c -> c.claim("roles", List.of("ADMIN")))))
                .hasStatus(HttpStatus.NO_CONTENT);
    }

    @Test
    @DisplayName("Roles [USER] can't delete (guard: passes now, must keep passing)")
    void userRoleCannotDelete() {
        assertThat(mvc.delete().uri("/api/orders/1")
                .header("Authorization", bearer(c -> c.claim("roles", List.of("USER")))))
                .hasStatus(HttpStatus.FORBIDDEN);
    }

    @Test
    @DisplayName("TODO 3: a token for another API (audience billing-api) is rejected with 401")
    void wrongAudience() {
        assertThat(mvc.get().uri("/api/orders").header("Authorization", bearer(c -> c.audience(List.of("billing-api")))))
                .hasStatus(HttpStatus.UNAUTHORIZED);
    }

    @Test
    @DisplayName("TODO 3: a token from another issuer is rejected with 401")
    void wrongIssuer() {
        assertThat(mvc.get().uri("/api/orders").header("Authorization", bearer(c -> c.issuer("https://evil.example.org"))))
                .hasStatus(HttpStatus.UNAUTHORIZED);
    }
}
