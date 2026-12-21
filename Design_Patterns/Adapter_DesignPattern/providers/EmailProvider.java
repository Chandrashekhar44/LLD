package Design_Patterns.Adapter_DesignPattern.providers;

public class EmailProvider {

    public void sendEmail(String email,String subject,String body){
        System.out.println("Email sent to" + email);
        System.out.println("subject" + subject);

        System.out.println("Message" + body);
    }
    
}
