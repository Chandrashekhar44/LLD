package Design_Patterns.Decorator_DesignPattern.API_Gateway.decorators;

import Design_Patterns.Decorator_DesignPattern.API_Gateway.Interfaces.RequestProcessor;
import Design_Patterns.Decorator_DesignPattern.API_Gateway.models.ApiRequest;
import Design_Patterns.Decorator_DesignPattern.API_Gateway.models.RequestContext;

public class EncryptionDecorator extends RequestDecorator {

    public EncryptionDecorator(RequestProcessor processor) {
        super(processor);
    }

    @Override
    public void process(ApiRequest request, RequestContext context) {

        System.out.println("Encrypting request payload...");

        request.setPayload("ENCRYPTED(" + request.getPayload() + ")");

        processor.process(request, context);
    }
}
