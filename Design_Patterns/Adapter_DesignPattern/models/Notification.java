package Design_Patterns.Adapter_DesignPattern.models;

public class Notification {

     private String recipient;
    private String message;
    private String subject;

    public Notification(String recipient,String message,String subject){
        this.recipient = recipient;
        this.message= message;
        this.subject = subject;

    }

    public String getRecipient(){
        return recipient;
    }

    public String getMessage(){
        return message;
    }

    public String getSubject(){
        return subject;
    }
    
}
