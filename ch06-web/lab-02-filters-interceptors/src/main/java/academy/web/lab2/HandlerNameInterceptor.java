package academy.web.lab2;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.web.method.HandlerMethod;
import org.springframework.web.servlet.HandlerInterceptor;
import org.springframework.web.servlet.ModelAndView;

/**
 * Adds "X-Handler: PingController#ping" to every response, to help support staff find the code behind a URL.
 *
 * TODO 2: The header never reaches the client for @RestController methods. Why? Move it to where it works.
 */
public class HandlerNameInterceptor implements HandlerInterceptor {

    @Override
    public void postHandle(HttpServletRequest request, HttpServletResponse response, Object handler,
            ModelAndView modelAndView) {
        if (handler instanceof HandlerMethod method) {
            response.setHeader("X-Handler",
                    method.getBeanType().getSimpleName() + "#" + method.getMethod().getName());
        }
    }
}
