package academy.data.lab1;

import org.springframework.data.domain.Sort;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;

/**
 * Solution.
 * TODO 1: an entity graph fetches customer and lines with the orders in one SQL statement (left joins).
 *         Hibernate 6 de-duplicates the root entities itself, so there is no need for "distinct".
 * TODO 3: a constructor expression returns records straight from the result set; no entity is loaded or managed.
 */
public interface PurchaseOrderRepository extends JpaRepository<PurchaseOrder, Long> {

    @EntityGraph(attributePaths = {"customer", "lines"})
    @Query("select o from PurchaseOrder o")
    List<PurchaseOrder> findAllWithCustomerAndLines(Sort sort);

    @Query("""
            select new academy.data.lab1.CustomerTotal(c.name, sum(l.unitPrice * l.quantity))
            from OrderLine l join l.order o join o.customer c
            group by c.name
            order by c.name""")
    List<CustomerTotal> totalsPerCustomer();
}
