package academy.data.lab2;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class SupplierImportService {

    private final SupplierRepository suppliers;

    public SupplierImportService(SupplierRepository suppliers) {
        this.suppliers = suppliers;
    }

    /**
     * TODO 2: Imported suppliers stay PENDING, although activate() is called inside a transaction.
     *         Hint: what does save() do with an entity whose id is already set? Which object is managed afterwards?
     */
    @Transactional
    public void importAndActivate(String code, String name) {
        Supplier supplier = new Supplier(code, name);
        suppliers.save(supplier);
        supplier.activate();
    }
}
