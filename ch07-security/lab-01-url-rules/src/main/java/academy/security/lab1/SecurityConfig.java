package academy.security.lab1;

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
 * TODO 1: Anonymous users can't browse, and any logged-in user can delete. Fix the rule order.
 * TODO 2: Deny by default.
 * TODO 3: Make real errors visible to anonymous callers. (Since Spring Security 6, the ERROR dispatch to /error is
 *         authorized too.)
 */
@Configuration
public class SecurityConfig {

    @Bean
    SecurityFilterChain api(HttpSecurity http) throws Exception {
        return http
                .authorizeHttpRequests(auth -> auth
                        .requestMatchers("/api/**").authenticated()
                        .requestMatchers(HttpMethod.GET, "/api/products/**").permitAll()
                        .requestMatchers(HttpMethod.DELETE, "/api/products/**").hasRole("ADMIN")
                        .anyRequest().authenticated())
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
