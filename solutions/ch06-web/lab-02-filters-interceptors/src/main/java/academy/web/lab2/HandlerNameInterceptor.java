package academy.web.lab2;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.web.method.HandlerMethod;
import org.springframework.web.servlet.HandlerInterceptor;

/**
 * Solution (TODO 2): preHandle runs after the handler is chosen but before it runs, so the handler is known and
 * the response is not committed yet. postHandle runs after a @ResponseBody has been written and flushed.
 */
public class HandlerNameInterceptor implements HandlerInterceptor {

    @Override
    public boolean preHandle(HttpServletRequest request, HttpServletResponse response, Object handler) {
        if (handler instanceof HandlerMethod method) {
            response.setHeader("X-Handler",
                    method.getBeanType().getSimpleName() + "#" + method.getMethod().getName());
        }
        return true;
    }
}
