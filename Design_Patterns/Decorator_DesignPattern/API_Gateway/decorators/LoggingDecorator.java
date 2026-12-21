package Design_Patterns.Decorator_DesignPattern.API_Gateway.decorators;

import Design_Patterns.Decorator_DesignPattern.API_Gateway.Interfaces.RequestProcessor;
import Design_Patterns.Decorator_DesignPattern.API_Gateway.models.ApiRequest;
import Design_Patterns.Decorator_DesignPattern.API_Gateway.models.RequestContext;

public class LoggingDecorator extends RequestDecorator {

    public LoggingDecorator(RequestProcessor processor) {
        super(processor);
    }

    @Override
    public void process(ApiRequest request, RequestContext context) {

        System.out.println("[LOG] " + request.getMethod()
                + " " + request.getEndPoint());

        processor.process(request, context);
    }
}
