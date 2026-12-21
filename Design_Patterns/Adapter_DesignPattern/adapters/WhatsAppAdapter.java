package Design_Patterns.Adapter_DesignPattern.adapters;

import Design_Patterns.Adapter_DesignPattern.interfaces.NotificationService;
import Design_Patterns.Adapter_DesignPattern.models.Notification;
import Design_Patterns.Adapter_DesignPattern.providers.WhatsAppProvider;

public class WhatsAppAdapter implements NotificationService {

    private final WhatsAppProvider whatsAppProvider;

    public WhatsAppAdapter(WhatsAppProvider whatsAppProvider){
        this.whatsAppProvider = whatsAppProvider;

    }

    @Override

    public void send(Notification notification){

        whatsAppProvider.sendWhatsAppMessage(notification.getRecipient(), notification.getMessage());

    }

    
}
