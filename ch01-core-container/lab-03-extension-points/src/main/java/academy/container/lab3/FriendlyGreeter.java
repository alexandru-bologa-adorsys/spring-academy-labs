package academy.container.lab3;

import org.springframework.stereotype.Component;

@Component
@LogCalls
public class FriendlyGreeter implements Greeter {

    @Override
    public String greet(String name) {
        return "Hello, " + name;
    }
}
