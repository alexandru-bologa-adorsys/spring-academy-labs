package academy.security.lab1;

import jakarta.servlet.DispatcherType;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.provisioning.InMemoryUserDetailsManager;
import org.springframework.security.web.SecurityFilterChain;

/**
 * A stateless API with HTTP Basic. Required rules:
 *   - anyone (also anonymous) may GET /api/products and /api/products/{id}
 *   - only ADMIN may DELETE /api/products/{id}
 *   - everything that has no explicit rule is denied, for everyone
 *   - an error in a public endpoint must show up as the real error (500), not as a 401
 *
 * Solution.
 * TODO 1: specific rules first. "/api/**" authenticated() used to match every API request before the GET and
 *         DELETE rules were ever looked at.
 * TODO 2: anyRequest().denyAll() as the last rule: an endpoint without a rule is closed, not open.
 * TODO 3: the ERROR dispatch is permitted, so the 500 from /error reaches the client instead of a 401.
 */
@Configuration
public class SecurityConfig {

    @Bean
    SecurityFilterChain api(HttpSecurity http) throws Exception {
        return http
                .authorizeHttpRequests(auth -> auth
                        .dispatcherTypeMatchers(DispatcherType.ERROR).permitAll()
                        .requestMatchers(HttpMethod.GET, "/api/products/**").permitAll()
                        .requestMatchers(HttpMethod.DELETE, "/api/products/**").hasRole("ADMIN")
                        .anyRequest().denyAll())
                .httpBasic(Customizer.withDefaults())
                .csrf(csrf -> csrf.disable())          // stateless API, no cookies: see the chapter on CSRF
                .build();
    }

    /** Demo users. {noop} means "stored in plain text": never do that outside a lab. */
    @Bean
    UserDetailsService users() {
        return new InMemoryUserDetailsManager(
                User.withUsername("alice").password("{noop}alice").roles("USER").build(),
                User.withUsername("admin").password("{noop}admin").roles("USER", "ADMIN").build());
    }
}
