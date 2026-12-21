package Design_Patterns.Decorator_DesignPattern.API_Gateway.core;

import Design_Patterns.Decorator_DesignPattern.API_Gateway.Interfaces.RequestProcessor;
import Design_Patterns.Decorator_DesignPattern.API_Gateway.models.ApiRequest;
import Design_Patterns.Decorator_DesignPattern.API_Gateway.models.RequestContext;

public class BasicRequestProcessor implements RequestProcessor {

    @Override

    public void process(ApiRequest request,RequestContext context){

        System.out.println("\nProcessing API request...");
        System.out.println("Endpoint: " + request.getEndPoint());
        System.out.println("Method: " + request.getMethod());
        System.out.println("Payload: " + request.getPayload());
        System.out.println("Request processed successfully.");

    }

    
}
