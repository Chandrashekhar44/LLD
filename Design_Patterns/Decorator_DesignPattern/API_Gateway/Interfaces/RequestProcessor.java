package Design_Patterns.Decorator_DesignPattern.API_Gateway.Interfaces;

import Design_Patterns.Decorator_DesignPattern.API_Gateway.models.ApiRequest;
import Design_Patterns.Decorator_DesignPattern.API_Gateway.models.RequestContext;

public interface RequestProcessor {

    void process(ApiRequest request,RequestContext context);
    
}
