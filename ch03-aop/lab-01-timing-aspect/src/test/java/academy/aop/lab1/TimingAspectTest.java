package academy.aop.lab1;

import academy.aop.lab1.TimingRecorder.Sample;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.math.BigDecimal;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

@SpringBootTest
class TimingAspectTest {

    @Autowired PricingService pricing;
    @Autowired ReportService reports;
    @Autowired TimingRecorder recorder;

    @BeforeEach
    void clear() {
        recorder.clear();
    }

    @Test
    @DisplayName("TODO 1: a call to a @Timed method is recorded as PricingService.quote / ok")
    void recordsTimedMethod() {
        pricing.quote("KB-1");
        assertThat(recorder.samples()).extracting(Sample::operation, Sample::outcome)
                .containsExactly(org.assertj.core.groups.Tuple.tuple("PricingService.quote", "ok"));
        assertThat(recorder.samples().get(0).nanos()).isPositive();
    }

    @Test
    @DisplayName("the result is returned unchanged (guard: passes now, must keep passing)")
    void keepsResult() {
        assertThat(pricing.quote("MS-2")).isEqualByComparingTo(new BigDecimal("19.90"));
    }

    @Test
    @DisplayName("TODO 2: a failing call is recorded as error, and the caller still gets the exception")
    void recordsFailures() {
        assertThatThrownBy(() -> pricing.quote("NOPE"))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("NOPE");
        assertThat(recorder.samples()).extracting(Sample::operation, Sample::outcome)
                .containsExactly(org.assertj.core.groups.Tuple.tuple("PricingService.quote", "error"));
    }

    @Test
    @DisplayName("Methods without @Timed are not recorded (guard: passes now, must keep passing)")
    void ignoresOthers() {
        pricing.vatRate();
        assertThat(recorder.samples()).isEmpty();
    }

    @Test
    @DisplayName("TODO 3: @Timed on a class times its public methods")
    void classLevelAnnotation() {
        reports.daily();
        assertThat(recorder.samples()).extracting(Sample::operation).containsExactly("ReportService.daily");
    }
}
