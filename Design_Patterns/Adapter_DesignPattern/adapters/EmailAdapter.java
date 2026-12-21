package Design_Patterns.Adapter_DesignPattern.adapters;

import Design_Patterns.Adapter_DesignPattern.interfaces.NotificationService;
import Design_Patterns.Adapter_DesignPattern.models.Notification;
import Design_Patterns.Adapter_DesignPattern.providers.EmailProvider;

public class EmailAdapter implements NotificationService{

    private final EmailProvider emailProvider;

    public EmailAdapter(EmailProvider emailProvider){
        this.emailProvider = emailProvider;

    }

    @Override

    public void send(Notification notification){
        emailProvider.sendEmail(notification.getRecipient(), notification.getSubject(), notification.getMessage());

    }
    
}
