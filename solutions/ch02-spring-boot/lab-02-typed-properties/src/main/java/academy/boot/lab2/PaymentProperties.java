package academy.boot.lab2;

import jakarta.validation.Valid;
import jakarta.validation.constraints.AssertTrue;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.boot.context.properties.bind.DefaultValue;
import org.springframework.validation.annotation.Validated;

import java.net.URI;
import java.time.Duration;
import java.util.List;

/**
 * Solution.
 * TODO 1: @ConfigurationProperties + registration via @ConfigurationPropertiesScan on the application class.
 *         Records use constructor binding; @DefaultValue supplies defaults, also inside the nested record.
 *         A bare @DefaultValue on the 'retry' component makes Boot create a Retry even when nothing under
 *         payments.retry is configured, so its own defaults apply.
 * TODO 2: @Validated turns on Bean Validation for the bound object. Startup fails with a
 *         BindValidationException that lists every violation. The https rule is a getter-style
 *         @AssertTrue method, because @Pattern only works on strings.
 */
@Validated
@ConfigurationProperties("payments")
public record PaymentProperties(
        @NotBlank String apiKey,
        @NotNull URI baseUrl,
        @DefaultValue("2s") Duration timeout,
        @DefaultValue("EUR") List<String> currencies,
        @Valid @DefaultValue Retry retry) {

    @AssertTrue(message = "payments.base-url must use https")
    public boolean isHttps() {
        return baseUrl == null || "https".equals(baseUrl.getScheme());
    }

    public record Retry(@DefaultValue("3") int maxAttempts, @DefaultValue("200ms") Duration backoff) {
    }
}
