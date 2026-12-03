package academy.data.lab2;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * Solution (TODO 2): the id is set, so SimpleJpaRepository.save() treats the entity as existing and calls
 * em.merge(). merge() copies the state onto a managed instance and returns that one; the object we created stays
 * detached, so activate() on it changes nothing in the database. Continue with the returned instance.
 */
@Service
public class SupplierImportService {

    private final SupplierRepository suppliers;

    public SupplierImportService(SupplierRepository suppliers) {
        this.suppliers = suppliers;
    }

    @Transactional
    public void importAndActivate(String code, String name) {
        Supplier supplier = suppliers.save(new Supplier(code, name));
        supplier.activate();
    }
}
