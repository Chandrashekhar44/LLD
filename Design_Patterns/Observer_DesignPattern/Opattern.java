package Design_Patterns.Observer_DesignPattern;

public class Opattern {

    public static void main(String[] args) {

        IChannel channel = new Channel("Chandu_Vlogs");

        ISubscriber subs1 = new Subscriber("Varun");
        ISubscriber subs2 = new Subscriber("Tarun");

        channel.subscribe(subs1);
        channel.subscribe(subs2);

        channel.uploadVideo("US trip along with buddies");

        channel.unsubscribe(subs1);

        channel.uploadVideo("Uk trip for meeting");
    }
}
