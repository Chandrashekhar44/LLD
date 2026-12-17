package Design_Patterns.Observer_DesignPattern;

import java.util.Set;
import java.util.concurrent.CopyOnWriteArraySet;

public class NotificationManager {

    private final Set<ISubscriber> subscribers = new CopyOnWriteArraySet<>();

    public void subscribe(ISubscriber subscriber) {
        subscribers.add(subscriber);
    }

    public void unsubscribe(ISubscriber subscriber) {
        subscribers.remove(subscriber);
    }

    public void notifySubscribers(String channelName, String videoTitle) {
        for (ISubscriber subscriber : subscribers) {
            subscriber.update(channelName, videoTitle);
        }
    }
}
