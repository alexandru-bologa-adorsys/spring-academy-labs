package academy.container.lab2;

import org.springframework.beans.factory.ObjectProvider;
import org.springframework.stereotype.Service;

/**
 * SOLUTION 3: a plain ChatNotifier parameter is a required dependency, so startup would fail with
 * NoSuchBeanDefinitionException. ObjectProvider is resolved lazily and can be asked "if available".
 * Unlike @Autowired(required = false) on a field, it works with constructor injection and final
 * fields, and it is evaluated at call time. getIfAvailable() throws if there are several candidates
 * and none is primary; getIfUnique() returns null (here: the fallback) in that case.
 */
@Service
public class MarketingService {

    private final ObjectProvider<ChatNotifier> chat;
    private final Notifier fallback;

    public MarketingService(ObjectProvider<ChatNotifier> chat, Notifier fallback) {
        this.chat = chat;
        this.fallback = fallback;
    }

    public String channelFor() {
        ChatNotifier chatNotifier = chat.getIfAvailable();
        return chatNotifier != null ? chatNotifier.channel() : fallback.channel();
    }
}
