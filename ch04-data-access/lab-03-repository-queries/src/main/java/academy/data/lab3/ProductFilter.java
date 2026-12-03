package academy.data.lab3;

import java.math.BigDecimal;

/** Search criteria from the shop's filter panel. Every field is optional (null = don't filter on it). */
public record ProductFilter(String nameContains, String category, BigDecimal maxPrice) {
}
