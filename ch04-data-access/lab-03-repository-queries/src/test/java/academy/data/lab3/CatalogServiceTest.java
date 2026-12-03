package academy.data.lab3;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

@SpringBootTest
class CatalogServiceTest {

    @Autowired CatalogService catalog;
    @Autowired ProductRepository products;

    @BeforeEach
    void setUp() {
        products.deleteAll();
        List<Product> all = new ArrayList<>(List.of(
                new Product("Spring in Action", "BOOKS", "45.00"),
                new Product("Java Concurrency", "BOOKS", "55.00"),
                new Product("Mechanical keyboard", "HARDWARE", "120.00"),
                new Product("Wireless mouse", "HARDWARE", "35.00")));
        for (int i = 1; i <= 80; i++) {
            all.add(new Product("Sticker " + i, "MERCH", String.valueOf(i)));
        }
        products.saveAll(all);
    }

    @Test
    @DisplayName("TODO 1: raisePrices returns the new prices")
    void returnsNewPrices() {
        List<Product> raised = catalog.raisePrices("BOOKS", 10);
        assertThat(raised).extracting(Product::getPrice)
                .usingElementComparator(BigDecimal::compareTo)
                .containsExactly(new BigDecimal("60.50"), new BigDecimal("49.50"));
    }

    @Test
    @DisplayName("TODO 2: filtering on category only")
    void categoryOnly() {
        Page<Product> page = catalog.search(new ProductFilter(null, "HARDWARE", null), PageRequest.of(0, 10));
        assertThat(page.getContent()).extracting(Product::getName)
                .containsExactlyInAnyOrder("Mechanical keyboard", "Wireless mouse");
    }

    @Test
    @DisplayName("TODO 2: filtering on name and max price, in any category")
    void nameAndPrice() {
        Page<Product> page = catalog.search(new ProductFilter("JAVA", null, new BigDecimal("60")), PageRequest.of(0, 10));
        assertThat(page.getContent()).extracting(Product::getName).containsExactly("Java Concurrency");
    }

    @Test
    @DisplayName("TODO 3: pages are capped at 50 items, and the total is still right")
    void pageSizeIsCapped() {
        Page<Product> page = catalog.search(new ProductFilter(null, "MERCH", null), PageRequest.of(0, 500));
        assertThat(page.getContent()).hasSize(50);
        assertThat(page.getTotalElements()).isEqualTo(80);
        assertThat(page.getTotalPages()).isEqualTo(2);
    }

    @Test
    @DisplayName("TODO 3: results are sorted by price, highest first, unless another sort is requested")
    void defaultSort() {
        Page<Product> byPrice = catalog.search(new ProductFilter(null, "MERCH", null), PageRequest.of(0, 3));
        assertThat(byPrice.getContent()).extracting(Product::getName)
                .containsExactly("Sticker 80", "Sticker 79", "Sticker 78");

        Page<Product> byName = catalog.search(new ProductFilter(null, "BOOKS", null),
                PageRequest.of(0, 5, Sort.by("name")));
        assertThat(byName.getContent()).extracting(Product::getName)
                .containsExactly("Java Concurrency", "Spring in Action");
    }
}
