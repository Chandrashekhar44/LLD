package Design_Patterns.Decorator_DesignPattern.API_Gateway.models;

public class RequestContext {

    private boolean authenticated;
    private boolean authorized;

    public boolean isAuthenticated(){
        return authenticated;
    }

    public void setAuthenticated(boolean authenticated){
        this.authenticated = authenticated;
    }

    public boolean isAuthorized(){
        return authorized;
    }

    public void setAuthorized(boolean authorized){
        this.authorized = authorized;
        
    }
    
}
