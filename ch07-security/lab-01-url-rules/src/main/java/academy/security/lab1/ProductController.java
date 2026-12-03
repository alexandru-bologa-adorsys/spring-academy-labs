package academy.security.lab1;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.Map;

@RestController
public class ProductController {

    /** Public: anyone may browse the catalog. */
    @GetMapping("/api/products")
    public List<Map<String, Object>> list() {
        return List.of(Map.of("id", 1, "name", "Keyboard"), Map.of("id", 2, "name", "Mouse"));
    }

    /** Public too. Product 999 triggers a bug in the catalog (it throws), which should be a plain 500. */
    @GetMapping("/api/products/{id}")
    public Map<String, Object> get(@PathVariable int id) {
        if (id == 999) {
            throw new IllegalStateException("catalog bug");
        }
        return Map.of("id", id, "name", "Product " + id);
    }

    /** Admins only. */
    @DeleteMapping("/api/products/{id}")
    public ResponseEntity<Void> delete(@PathVariable int id) {
        return ResponseEntity.noContent().build();
    }

    /** Someone left a debug endpoint in. Nobody should reach it through these rules. */
    @GetMapping("/internal/debug")
    public Map<String, String> debug() {
        return Map.of("secret", "db-password=hunter2");
    }
}
