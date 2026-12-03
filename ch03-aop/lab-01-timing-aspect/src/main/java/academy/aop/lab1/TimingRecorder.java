package academy.aop.lab1;

import org.springframework.stereotype.Component;

import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

/** Collects timing samples. In a real app this would be a Micrometer Timer (Chapter 8). */
@Component
public class TimingRecorder {

    public record Sample(String operation, String outcome, long nanos) {
    }

    private final List<Sample> samples = new CopyOnWriteArrayList<>();

    public void record(String operation, String outcome, long nanos) {
        samples.add(new Sample(operation, outcome, nanos));
    }

    public List<Sample> samples() {
        return List.copyOf(samples);
    }

    public void clear() {
        samples.clear();
    }
}
