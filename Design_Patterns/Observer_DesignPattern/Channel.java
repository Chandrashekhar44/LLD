package Design_Patterns.Observer_DesignPattern;

public class Channel implements IChannel {

    private final String name;
    private final NotificationManager notificationManager;

    public Channel(String name) {
        this.name = name;
        this.notificationManager = new NotificationManager();
    }

    @Override
    public void subscribe(ISubscriber subscriber) {
        notificationManager.subscribe(subscriber);
    }

    @Override
    public void unsubscribe(ISubscriber subscriber) {
        notificationManager.unsubscribe(subscriber);
    }

    @Override
    public void uploadVideo(String title) {
        System.out.println("\n[" + name + " uploaded \"" + title + "\"]");

        notificationManager.notifySubscribers(name, title);
    }
}
