package academy.web.lab2;

import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.InterceptorRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

/**
 * TODO 3: The single-page app at https://app.example.com calls /api/** from the browser, including PUT requests
 *         with JSON bodies. Allow that origin (and only that one) for GET and PUT on /api/**.
 */
@Configuration
public class WebConfig implements WebMvcConfigurer {

    @Override
    public void addInterceptors(InterceptorRegistry registry) {
        registry.addInterceptor(new HandlerNameInterceptor()).addPathPatterns("/api/**");
    }
}
