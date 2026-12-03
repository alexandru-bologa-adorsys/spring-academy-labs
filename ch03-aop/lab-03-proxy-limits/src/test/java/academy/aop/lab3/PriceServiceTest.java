package academy.aop.lab3;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.cache.CacheManager;

import java.math.BigDecimal;
import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

@SpringBootTest
class PriceServiceTest {

    @Autowired PriceService prices;
    @Autowired PriceBackend backend;
    @Autowired CacheManager caches;

    @BeforeEach
    void reset() {
        caches.getCacheNames().forEach(name -> caches.getCache(name).clear());
        backend.reset();
    }

    @Test
    @DisplayName("Calling price() directly is cached")
    void directCallIsCached() {
        prices.price("KB-1");
        prices.price("KB-1");
        assertThat(backend.lookups()).isEqualTo(1);
    }

    @Test
    @DisplayName("TODO 1: basketTotal looks each sku up once, also across baskets")
    void basketUsesCache() {
        BigDecimal first = prices.basketTotal(List.of("KB-1", "KB-1", "MOUSE"));
        prices.basketTotal(List.of("KB-1", "MOUSE"));
        assertThat(first).isEqualByComparingTo("130");
        assertThat(backend.lookups()).isEqualTo(2);
    }

    @Test
    @DisplayName("TODO 2: label() works and is cached")
    void labelIsCached() {
        assertThat(prices.label("KB-1")).isEqualTo("Product KB-1");
        assertThat(prices.label("KB-1")).isEqualTo("Product KB-1");
        assertThat(backend.lookups()).isEqualTo(1);
    }
}
