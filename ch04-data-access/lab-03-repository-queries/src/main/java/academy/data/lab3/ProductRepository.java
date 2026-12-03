package academy.data.lab3;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.math.BigDecimal;
import java.util.List;

public interface ProductRepository extends JpaRepository<Product, Long> {

    List<Product> findByCategoryOrderByName(String category);

    /** TODO 1: Look at what this bulk update does NOT do to entities that are already loaded. */
    @Modifying
    @Query("update Product p set p.price = p.price * :factor where p.category = :category")
    int multiplyPrices(@Param("category") String category, @Param("factor") BigDecimal factor);

    /** TODO 2: A derived query has a fixed shape. Passing null doesn't mean "any". */
    List<Product> findByNameContainingIgnoreCaseAndCategoryAndPriceLessThanEqual(
            String name, String category, BigDecimal maxPrice);
}
