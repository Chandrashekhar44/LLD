package Design_Patterns.Decorator_DesignPattern.API_Gateway.models;

public class ApiRequest {

    private final String userId;
    private final String endpoint;
    private final String method;
    private String payload;

    public ApiRequest(String userId,String endpoint,String method,String payload){
        this.userId = userId;
        this.endpoint = endpoint;
        this.method = method;
        this.payload = payload;

    }

    public String getUserId(){
        return userId;
    }

    public String getEndPoint(){
        return endpoint;
    }

    public String getMethod(){
        return method;
    }

    public String getPayload(){
        return  payload;
    }

    public void setPayload(String p){
        payload = p;
    }
    
}
