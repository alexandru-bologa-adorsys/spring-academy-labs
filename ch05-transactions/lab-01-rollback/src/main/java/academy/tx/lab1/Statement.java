package academy.tx.lab1;

import java.util.List;

public record Statement(String owner, long balanceCents, List<String> lines) {
}
