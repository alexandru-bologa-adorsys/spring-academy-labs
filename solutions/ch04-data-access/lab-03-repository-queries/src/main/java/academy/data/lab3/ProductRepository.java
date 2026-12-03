package academy.data.lab3;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.math.BigDecimal;
import java.util.List;

/**
 * Solution.
 * TODO 1: clearAutomatically clears the persistence context after the bulk update, so the next query loads fresh
 *         instances. flushAutomatically writes pending changes first, so they aren't lost by the clear.
 * TODO 2: JpaSpecificationExecutor adds findAll(Specification, Pageable).
 */
public interface ProductRepository extends JpaRepository<Product, Long>, JpaSpecificationExecutor<Product> {

    List<Product> findByCategoryOrderByName(String category);

    @Modifying(flushAutomatically = true, clearAutomatically = true)
    @Query("update Product p set p.price = p.price * :factor where p.category = :category")
    int multiplyPrices(@Param("category") String category, @Param("factor") BigDecimal factor);
}
