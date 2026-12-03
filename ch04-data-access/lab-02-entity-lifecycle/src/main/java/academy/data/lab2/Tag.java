package academy.data.lab2;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;

import java.util.Objects;

/**
 * TODO 3: equals and hashCode are based on the generated id. Before persist, id is null, so all new tags are
 *         "equal" to each other. After persist, the hashCode changes, and a HashSet can no longer find the tag.
 *         Rewrite equals and hashCode so both tests in TagTest pass.
 */
@Entity
public class Tag {

    @Id
    @GeneratedValue
    private Long id;

    private String name;

    protected Tag() {
    }

    public Tag(String name) {
        this.name = name;
    }

    public Long getId() { return id; }

    public String getName() { return name; }

    @Override
    public boolean equals(Object o) {
        return o instanceof Tag other && Objects.equals(id, other.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id);
    }
}
