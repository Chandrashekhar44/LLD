package Design_Patterns.Adapter_DesignPattern;

import Design_Patterns.Adapter_DesignPattern.adapters.EmailAdapter;
import Design_Patterns.Adapter_DesignPattern.adapters.SMSAdapter;
import Design_Patterns.Adapter_DesignPattern.adapters.WhatsAppAdapter;
import Design_Patterns.Adapter_DesignPattern.models.Notification;
import Design_Patterns.Adapter_DesignPattern.providers.EmailProvider;
import Design_Patterns.Adapter_DesignPattern.providers.SMSProvider;
import Design_Patterns.Adapter_DesignPattern.providers.WhatsAppProvider;
import Design_Patterns.Adapter_DesignPattern.interfaces.NotificationService;

public class Main {

    public static void main(String[] args){

    Notification notification = new Notification("chandu97gmail.com", "Your order has been shipped", "Order update");

    NotificationService emailService =new EmailAdapter(new EmailProvider());

    NotificationService smService = new SMSAdapter(new SMSProvider());

    NotificationService whatsAppService = new WhatsAppAdapter(new WhatsAppProvider());

    emailService.send(notification);
    smService.send(notification);;
    whatsAppService.send(notification);



    




    } 
    
}
