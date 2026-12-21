package Design_Patterns.Decorator_DesignPattern.API_Gateway.decorators;

import Design_Patterns.Decorator_DesignPattern.API_Gateway.Interfaces.RequestProcessor;
import Design_Patterns.Decorator_DesignPattern.API_Gateway.models.ApiRequest;
import Design_Patterns.Decorator_DesignPattern.API_Gateway.models.RequestContext;

public class AuthorizationDecorator extends RequestDecorator {

    public AuthorizationDecorator(RequestProcessor processor) {
        super(processor);
    }

    @Override
    public void process(ApiRequest request, RequestContext context) {

        System.out.println("Checking user permissions...");

        if (!context.isAuthenticated()) {
            System.out.println("Authorization denied: user not authenticated.");
            return;
        }

        context.setAuthorized(true);

        System.out.println("Authorization successful.");

        processor.process(request, context);
    }
}