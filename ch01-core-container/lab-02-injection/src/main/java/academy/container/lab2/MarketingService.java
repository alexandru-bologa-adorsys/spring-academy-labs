package academy.container.lab2;

import org.springframework.beans.factory.ObjectProvider;
import org.springframework.stereotype.Service;

/**
 * Marketing messages use a chat channel when the deployment has one, and the default Notifier otherwise.
 * This app has no ChatNotifier bean, and the service must still start and work.
 *
 * TODO 3: Implement channelFor() with the injected ObjectProvider: return the chat notifier's channel
 *  if a ChatNotifier bean exists, and the fallback's channel otherwise.
 *  - What would happen at startup if the constructor took a plain "ChatNotifier chat" parameter?
 *  - Why is ObjectProvider nicer than @Autowired(required = false) on a field?
 *  - What does getIfUnique() do differently from getIfAvailable() when there are two ChatNotifiers?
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
        return "TODO";
    }
}
