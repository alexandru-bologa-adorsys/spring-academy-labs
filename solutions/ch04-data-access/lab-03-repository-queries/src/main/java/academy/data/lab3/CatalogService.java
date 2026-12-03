package academy.data.lab3;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.util.List;

/**
 * Solution.
 * TODO 1: see ProductRepository (clearAutomatically).
 * TODO 2: ProductSpecs builds the where clause from the fields that are set.
 * TODO 3: a sanitised Pageable goes to the repository, which runs the page query plus a count query.
 */
@Service
public class CatalogService {

    static final int MAX_PAGE_SIZE = 50;

    private final ProductRepository products;

    public CatalogService(ProductRepository products) {
        this.products = products;
    }

    @Transactional
    public List<Product> raisePrices(String category, int percent) {
        List<Product> before = products.findByCategoryOrderByName(category);
        products.multiplyPrices(category, BigDecimal.valueOf(100 + percent).movePointLeft(2));
        return products.findByCategoryOrderByName(category);
    }

    @Transactional(readOnly = true)
    public Page<Product> search(ProductFilter filter, Pageable pageable) {
        Sort sort = pageable.getSort().isSorted() ? pageable.getSort() : Sort.by(Sort.Direction.DESC, "price");
        Pageable safe = PageRequest.of(pageable.getPageNumber(), Math.min(pageable.getPageSize(), MAX_PAGE_SIZE), sort);
        return products.findAll(ProductSpecs.matching(filter), safe);
    }
}
