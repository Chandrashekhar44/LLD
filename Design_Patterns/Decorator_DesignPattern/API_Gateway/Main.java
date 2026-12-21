package Design_Patterns.Decorator_DesignPattern.API_Gateway;

import Design_Patterns.Decorator_DesignPattern.API_Gateway.Interfaces.RequestProcessor;
import Design_Patterns.Decorator_DesignPattern.API_Gateway.core.BasicRequestProcessor;
import Design_Patterns.Decorator_DesignPattern.API_Gateway.decorators.AuthenticationDecorator;
import Design_Patterns.Decorator_DesignPattern.API_Gateway.decorators.AuthorizationDecorator;
import Design_Patterns.Decorator_DesignPattern.API_Gateway.decorators.EncryptionDecorator;
import Design_Patterns.Decorator_DesignPattern.API_Gateway.decorators.LoggingDecorator;
import Design_Patterns.Decorator_DesignPattern.API_Gateway.decorators.RateLimitDecorator;
import Design_Patterns.Decorator_DesignPattern.API_Gateway.models.ApiRequest;
import Design_Patterns.Decorator_DesignPattern.API_Gateway.models.RequestContext;

public class Main {

    public static void main(String[] args) {

        ApiRequest request = new ApiRequest(
                "USER101",
                "/api/orders",
                "POST",
                "Order Details"
        );

        RequestContext context = new RequestContext();

        RequestProcessor processor =
                new LoggingDecorator(
                        new RateLimitDecorator(
                                new AuthenticationDecorator(
                                        new AuthorizationDecorator(
                                                new EncryptionDecorator(
                                                        new BasicRequestProcessor()
                                                )
                                        )
                                )
                        )
                );

        processor.process(request, context);
    }
}
