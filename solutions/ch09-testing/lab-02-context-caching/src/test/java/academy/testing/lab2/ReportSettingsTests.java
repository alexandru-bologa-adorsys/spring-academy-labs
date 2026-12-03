package academy.testing.lab2;

import org.junit.jupiter.api.Order;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;

import static org.assertj.core.api.Assertions.assertThat;

/** Solution (TODO 3): the page size comes from application-test.properties, shared by every test class. */
@Order(3)
class ReportSettingsTests extends IntegrationTest {

    @Autowired ReportSettings settings;

    @Test
    void testsUseLargerPages() {
        assertThat(settings.pageSize()).isEqualTo(50);
    }
}
