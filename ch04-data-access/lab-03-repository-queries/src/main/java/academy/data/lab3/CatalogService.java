package academy.data.lab3;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.util.List;

@Service
public class CatalogService {

    static final int MAX_PAGE_SIZE = 50;

    private final ProductRepository products;

    public CatalogService(ProductRepository products) {
        this.products = products;
    }

    /**
     * Raises the prices of a category and returns the products with their NEW prices.
     * TODO 1: It returns the old prices, although the database has the new ones. Fix it in the repository.
     */
    @Transactional
    public List<Product> raisePrices(String category, int percent) {
        List<Product> before = products.findByCategoryOrderByName(category);   // e.g. for an audit log
        products.multiplyPrices(category, BigDecimal.valueOf(100 + percent).movePointLeft(2));
        return products.findByCategoryOrderByName(category);
    }

    /**
     * TODO 2: Any combination of filter fields can be set. Build the query from the fields that are present.
     *         Hint: let ProductRepository also extend JpaSpecificationExecutor<Product>.
     * TODO 3: Return the requested page, never more than MAX_PAGE_SIZE items per page, sorted by price
     *         (highest first) unless the caller asked for another order.
     */
    @Transactional(readOnly = true)
    public Page<Product> search(ProductFilter filter, Pageable pageable) {
        List<Product> found = products.findByNameContainingIgnoreCaseAndCategoryAndPriceLessThanEqual(
                filter.nameContains(), filter.category(), filter.maxPrice());
        return new PageImpl<>(found, pageable, found.size());
    }
}
