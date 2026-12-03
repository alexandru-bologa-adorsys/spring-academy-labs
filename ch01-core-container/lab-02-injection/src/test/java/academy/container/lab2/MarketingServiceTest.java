package academy.container.lab2;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import static org.assertj.core.api.Assertions.assertThat;

@SpringBootTest
class MarketingServiceTest {

    @Autowired MarketingService marketing;

    @Test
    @DisplayName("TODO 3: falls back to the default notifier when there is no chat channel")
    void fallsBackToSms() {
        assertThat(marketing.channelFor()).isEqualTo("sms");
    }
}
