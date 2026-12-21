package Design_Patterns.Decorator_DesignPattern.API_Gateway.decorators;

import Design_Patterns.Decorator_DesignPattern.API_Gateway.Interfaces.RequestProcessor;
import Design_Patterns.Decorator_DesignPattern.API_Gateway.models.ApiRequest;
import Design_Patterns.Decorator_DesignPattern.API_Gateway.models.RequestContext;

public class AuthenticationDecorator extends RequestDecorator{

    public AuthenticationDecorator(RequestProcessor processor){
        super(processor);

    }

    @Override
    public void process(ApiRequest request, RequestContext context) {

        System.out.println("Authenticating user...");

        if (request.getUserId() == null || request.getUserId().isEmpty()) {
            System.out.println("Authentication failed.");
            return;
        }

        context.setAuthenticated(true);

        System.out.println("Authentication successful.");

        processor.process(request, context);
    }
    
}
