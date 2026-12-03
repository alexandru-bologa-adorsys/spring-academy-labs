package academy.container.lab3;

import academy.container.lab3.reports.AuditReport;
import academy.container.lab3.reports.YearlyReport;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.context.ConfigurableApplicationContext;

import static org.assertj.core.api.Assertions.assertThat;

@SpringBootTest
class LazyReportsPostProcessorTest {

    @Autowired ConfigurableApplicationContext context;

    @Test
    @DisplayName("TODO 2: report beans are not created at startup, but are created on first use")
    void reportsAreLazy() {
        var beanFactory = context.getBeanFactory();
        assertThat(beanFactory.containsSingleton("yearlyReport")).as("yearlyReport created at startup").isFalse();
        assertThat(beanFactory.containsSingleton("auditReport")).as("auditReport created at startup").isFalse();

        assertThat(context.getBean(YearlyReport.class).title()).isEqualTo("Yearly report");
        assertThat(beanFactory.containsSingleton("yearlyReport")).isTrue();
        assertThat(beanFactory.containsSingleton("auditReport")).as("auditReport still untouched").isFalse();
        assertThat(context.getBean(AuditReport.class)).isNotNull();
    }

    @Test
    @DisplayName("Other beans are still created eagerly")
    void othersStayEager() {
        assertThat(context.getBeanFactory().containsSingleton("callLog")).isTrue();
    }
}
