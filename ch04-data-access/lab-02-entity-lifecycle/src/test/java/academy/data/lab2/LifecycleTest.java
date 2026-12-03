package academy.data.lab2;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import static org.assertj.core.api.Assertions.assertThat;

/** Not @Transactional on purpose: each service call commits, and the assertions read what really got stored. */
@SpringBootTest
class LifecycleTest {

    @Autowired MemberService memberService;
    @Autowired MemberRepository members;
    @Autowired SupplierImportService importService;
    @Autowired SupplierRepository suppliers;

    @Test
    @DisplayName("TODO 1: a changed email is stored by dirty checking")
    void emailChangeIsStored() {
        long id = members.save(new Member("old@shop.test")).getId();

        memberService.changeEmail(id, "new@shop.test");

        assertThat(members.findById(id).orElseThrow().getEmail()).isEqualTo("new@shop.test");
    }

    @Test
    @DisplayName("TODO 2: an imported supplier is stored as ACTIVE")
    void importedSupplierIsActive() {
        importService.importAndActivate("ERP-0042", "Keyboards Ltd");

        assertThat(suppliers.findById("ERP-0042").orElseThrow().getStatus()).isEqualTo(Supplier.Status.ACTIVE);
    }
}
