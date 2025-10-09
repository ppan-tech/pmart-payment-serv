package com.pmart.pmartpaymentserv.controllers;

import com.pmart.pmartpaymentserv.dtos.PaymentRequestDTO;
import com.pmart.pmartpaymentserv.exceptions.PaymentErrorCode;
import com.pmart.pmartpaymentserv.exceptions.PaymentProcessingException;
import com.pmart.pmartpaymentserv.paymentgateways.PaymentGateway;
import com.pmart.pmartpaymentserv.paymentgateways.PaymentGatewayFactory;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/payments/v1")
public class PaymentController {
    private final PaymentGatewayFactory factory;

    public PaymentController(PaymentGatewayFactory factory) {
        this.factory = factory;
    }

    @PostMapping("/initiate")
    public ResponseEntity<String>  initiatePayment(@RequestParam String gateway,
                                  @RequestBody PaymentRequestDTO paymentRequest){

        try {
            PaymentGateway paymentGateway = factory.getGateway(gateway);
            String link = paymentGateway.generatePaymentLink(paymentRequest);
            return ResponseEntity.ok(link);//this returns "Payment link for the requested order"
        } catch (PaymentProcessingException ex) {
            throw ex; // already wrapped with code, no need to re-wrap
        } catch (Exception ex) {
            // Wrap ANY exception (StripeException, NullPointer, etc.).This is a fallback, per my Architecture.
            throw new PaymentProcessingException("Failed to process payment for gateway: " + gateway, gateway, PaymentErrorCode.UNKNOWN_ERROR);
        }
    }
}
    /*
      Note that : If something fails that’s not gateway-specific (e.g., misconfiguration, network issues, coding errors),
      then we will still wrap it in a unified PaymentProcessingException with a generic code.
    */
