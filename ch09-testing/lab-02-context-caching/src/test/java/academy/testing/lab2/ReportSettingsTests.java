package academy.testing.lab2;

import org.junit.jupiter.api.Order;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import static org.assertj.core.api.Assertions.assertThat;

@Order(3)
@SpringBootTest(properties = "reports.page-size=50")
class ReportSettingsTests {

    @Autowired ReportSettings settings;

    @Test
    void testsUseLargerPages() {
        assertThat(settings.pageSize()).isEqualTo(50);
    }
}
