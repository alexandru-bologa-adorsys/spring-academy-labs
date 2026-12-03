package academy.container.lab2;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.context.TestConfiguration;
import org.springframework.context.annotation.Bean;

import static org.assertj.core.api.Assertions.assertThat;

@SpringBootTest
class MarketingServiceWithChatTest {

    @TestConfiguration
    static class ChatConfig {
        @Bean
        ChatNotifier whatsapp() {
            return new ChatNotifier() {
                @Override public String channel() { return "whatsapp"; }
                @Override public void send(String to, String text) { }
            };
        }
    }

    @Autowired MarketingService marketing;

    @Test
    @DisplayName("TODO 3: uses the chat channel when the deployment has one")
    void usesChat() {
        assertThat(marketing.channelFor()).isEqualTo("whatsapp");
    }
}
