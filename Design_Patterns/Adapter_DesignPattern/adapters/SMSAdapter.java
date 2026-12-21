package Design_Patterns.Adapter_DesignPattern.adapters;

import Design_Patterns.Adapter_DesignPattern.interfaces.NotificationService;
import Design_Patterns.Adapter_DesignPattern.models.Notification;
import Design_Patterns.Adapter_DesignPattern.providers.SMSProvider;

public class SMSAdapter implements NotificationService {

    private final SMSProvider smsProvider;

    public SMSAdapter(SMSProvider smsProvider){
        this.smsProvider = smsProvider;

    }

    @Override

    public void send(Notification notification){
         smsProvider.dispatchSMS(notification.getRecipient(), notification.getMessage());

    }
    
}
