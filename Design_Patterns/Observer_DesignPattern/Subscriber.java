package Design_Patterns.Observer_DesignPattern;

public class Subscriber implements ISubscriber {

    private final String name;

    public Subscriber(String name) {
        this.name = name;
    }

    @Override
    public void update(String channelName, String videoTitle) {
        System.out.println(
            "Hey " + name + ", " +
            channelName + " uploaded a new video: " + videoTitle
        );
    }
}
