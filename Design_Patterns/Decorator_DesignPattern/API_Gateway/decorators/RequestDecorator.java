package Design_Patterns.Decorator_DesignPattern.API_Gateway.decorators;

import Design_Patterns.Decorator_DesignPattern.API_Gateway.Interfaces.RequestProcessor;
import Design_Patterns.Decorator_DesignPattern.API_Gateway.models.ApiRequest;
import Design_Patterns.Decorator_DesignPattern.API_Gateway.models.RequestContext;

public abstract class RequestDecorator implements RequestProcessor{

    protected final RequestProcessor processor;

    public RequestDecorator(RequestProcessor processor){
        this.processor = processor;

    }

    @Override
    public void process(ApiRequest request,RequestContext context){
         processor.process(request, context);

    }
    
}
