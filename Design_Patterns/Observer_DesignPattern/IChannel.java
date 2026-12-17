package Design_Patterns.Observer_DesignPattern;

public interface IChannel {
    void subscribe(ISubscriber subscriber);
    void unsubscribe(ISubscriber subscriber);
    void uploadVideo(String title);
}


