package academy.data.lab3;

import org.springframework.data.jpa.domain.Specification;

import java.math.BigDecimal;

/** Solution (TODO 2): one small Specification per filter field; combined only for the fields that are set. */
final class ProductSpecs {

    private ProductSpecs() {
    }

    static Specification<Product> matching(ProductFilter filter) {
        Specification<Product> spec = (root, query, cb) -> cb.conjunction();
        if (filter.nameContains() != null) {
            spec = spec.and(nameContains(filter.nameContains()));
        }
        if (filter.category() != null) {
            spec = spec.and(inCategory(filter.category()));
        }
        if (filter.maxPrice() != null) {
            spec = spec.and(costsAtMost(filter.maxPrice()));
        }
        return spec;
    }

    static Specification<Product> nameContains(String text) {
        return (root, query, cb) -> cb.like(cb.lower(root.get("name")), "%" + text.toLowerCase() + "%");
    }

    static Specification<Product> inCategory(String category) {
        return (root, query, cb) -> cb.equal(root.get("category"), category);
    }

    static Specification<Product> costsAtMost(BigDecimal max) {
        return (root, query, cb) -> cb.lessThanOrEqualTo(root.get("price"), max);
    }
}
