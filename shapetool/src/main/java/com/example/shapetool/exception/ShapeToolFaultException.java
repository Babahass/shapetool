package com.example.shapetool.exception;

import org.springframework.ws.soap.server.endpoint.annotation.FaultCode;
import org.springframework.ws.soap.server.endpoint.annotation.SoapFault;

/**
 * Thrown when input validation fails. Maps directly to a SOAP Client fault.
 */
@SoapFault(faultCode = FaultCode.CLIENT)
public class ShapeToolFaultException extends RuntimeException {

    public ShapeToolFaultException(String message) {
        super(message);
    }
}
