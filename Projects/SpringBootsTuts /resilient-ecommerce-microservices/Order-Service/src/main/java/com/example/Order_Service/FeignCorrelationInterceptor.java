package com.example.Order_Service;

import feign.RequestInterceptor;
import feign.RequestTemplate;
import org.slf4j.MDC;
import org.springframework.stereotype.Component;

@Component
public class FeignCorrelationInterceptor implements RequestInterceptor {
   private static final String CORRELATION_ID_HEADER="X-Correlation-Id";
    @Override
    public void apply(RequestTemplate requestTemplate) {
        String correlationId= MDC.get("correlationId");
        if (correlationId!=null){
            requestTemplate.header(CORRELATION_ID_HEADER,correlationId);
        }
    }
}
