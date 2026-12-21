package Design_Patterns.Adapter_DesignPattern.providers;

public class WhatsAppProvider {

    public void sendWhatsAppMessage(String phoneNumber, String content) {
        System.out.println("WhatsApp message sent to: " + phoneNumber);
        System.out.println("Message: " + content);
    }
}