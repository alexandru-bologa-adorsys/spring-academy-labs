package academy.data.lab2;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;

/**
 * Solution (TODO 3): equal only when both ids are set and the same, so a new tag is only equal to itself.
 * hashCode is a per-class constant, so it doesn't change when persist assigns the id. (A constant hash code makes
 * large hash sets slower; entity sets are rarely large. A natural, immutable business key is the alternative.)
 * instanceof instead of getClass() keeps Hibernate proxies (subclasses) equal to the real instance.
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
        if (this == o) return true;
        return o instanceof Tag other && id != null && id.equals(other.getId());
    }

    @Override
    public int hashCode() {
        return Tag.class.hashCode();
    }
}
