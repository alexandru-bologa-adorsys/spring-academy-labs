package academy.data.lab2;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.HashSet;
import java.util.Set;

import static org.assertj.core.api.Assertions.assertThat;

@SpringBootTest
class TagTest {

    @Autowired TagRepository tags;

    @Test
    @DisplayName("TODO 3: two different new tags are not equal")
    void newTagsAreDistinct() {
        Set<Tag> set = new HashSet<>();
        set.add(new Tag("spring"));
        set.add(new Tag("java"));
        assertThat(set).hasSize(2);
    }

    @Test
    @DisplayName("TODO 3: a tag can still be found in a HashSet after it was saved")
    void stableHashCode() {
        Tag tag = new Tag("jpa");
        Set<Tag> set = new HashSet<>(Set.of(tag));

        tags.save(tag);                                   // persist assigns the id to this same instance

        assertThat(tag.getId()).isNotNull();
        assertThat(set.contains(tag)).isTrue();
        assertThat(tags.findById(tag.getId()).orElseThrow()).isEqualTo(tag);   // a different instance, same row
    }
}
