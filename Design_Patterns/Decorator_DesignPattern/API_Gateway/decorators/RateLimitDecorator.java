package Design_Patterns.Decorator_DesignPattern.API_Gateway.decorators;

import Design_Patterns.Decorator_DesignPattern.API_Gateway.Interfaces.RequestProcessor;
import Design_Patterns.Decorator_DesignPattern.API_Gateway.models.ApiRequest;
import Design_Patterns.Decorator_DesignPattern.API_Gateway.models.RequestContext;

public class RateLimitDecorator extends RequestDecorator {

    private static final int MAX_REQUESTS = 5;
    private static int requestCount = 0;

    public RateLimitDecorator(RequestProcessor processor) {
        super(processor);
    }

    @Override
    public void process(ApiRequest request, RequestContext context) {

        System.out.println("Checking rate limit...");

        if (requestCount >= MAX_REQUESTS) {
            System.out.println("Rate limit exceeded.");
            return;
        }

        requestCount++;

        System.out.println("Rate limit check passed.");

        processor.process(request, context);
    }
}
