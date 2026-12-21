package Design_Patterns.Adapter_DesignPattern.providers;

public class SMSProvider {

    public void dispatchSMS(String phoneNumber, String text) {
        System.out.println("SMS sent to: " + phoneNumber);
        System.out.println("Message: " + text);
    }
}