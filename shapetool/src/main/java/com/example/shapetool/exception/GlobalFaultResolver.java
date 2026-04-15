package com.example.shapetool.exception;

import org.springframework.core.Ordered;
import org.springframework.ws.soap.server.endpoint.SoapFaultAnnotationExceptionResolver;
import org.springframework.stereotype.Component;

/**
 * Resolves @SoapFault-annotated exceptions into proper SOAP Fault responses.
 */
@Component
public class GlobalFaultResolver extends SoapFaultAnnotationExceptionResolver {

    public GlobalFaultResolver() {
        setOrder(Ordered.HIGHEST_PRECEDENCE);
    }
}
