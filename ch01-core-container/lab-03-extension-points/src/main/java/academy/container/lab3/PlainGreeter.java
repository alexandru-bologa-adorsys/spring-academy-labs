package academy.container.lab3;

import org.springframework.stereotype.Component;

/** Not annotated: must NOT be proxied or logged. */
@Component
public class PlainGreeter implements Greeter {

    @Override
    public String greet(String name) {
        return "Hi " + name;
    }
}
