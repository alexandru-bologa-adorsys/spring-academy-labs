package academy.security.lab3;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.oauth2.jwt.JwtDecoder;
import org.springframework.security.oauth2.jwt.NimbusJwtDecoder;
import org.springframework.security.web.SecurityFilterChain;

import java.security.KeyPair;
import java.security.interfaces.RSAPublicKey;

/**
 * The orders API accepts access tokens from the shop's identity provider.
 *
 * TODO 1: Reading orders requires the "orders.read" scope. Today any valid token can read them.
 *
 * TODO 2: Deleting requires the ADMIN role. The provider puts roles in a custom "roles" claim, for example
 *         "roles": ["ADMIN"]. Spring only maps the "scope" claim (to SCOPE_... authorities), so hasRole("ADMIN")
 *         never matches. Map the roles claim to ROLE_... authorities, and keep the scopes.
 *
 * TODO 3: The provider issues tokens for several APIs. Only accept tokens whose audience ("aud") contains
 *         "orders-api", and whose issuer is DevJwtKeys.ISSUER. Expiry is already checked by default.
 */
@Configuration
public class SecurityConfig {

    @Bean
    SecurityFilterChain api(HttpSecurity http) throws Exception {
        return http
                .authorizeHttpRequests(auth -> auth
                        .requestMatchers(HttpMethod.GET, "/api/orders/**").authenticated()
                        .requestMatchers(HttpMethod.DELETE, "/api/orders/**").hasRole("ADMIN")
                        .anyRequest().denyAll())
                .oauth2ResourceServer(rs -> rs.jwt(Customizer.withDefaults()))
                .sessionManagement(s -> s.sessionCreationPolicy(SessionCreationPolicy.STATELESS))
                .build();
    }

    @Bean
    JwtDecoder jwtDecoder(KeyPair keys) {
        return NimbusJwtDecoder.withPublicKey((RSAPublicKey) keys.getPublic()).build();
    }
}
