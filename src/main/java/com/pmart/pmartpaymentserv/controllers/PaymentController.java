package com.pmart.pmartpaymentserv.controllers;

import com.pmart.pmartpaymentserv.dtos.PaymentRequestDTO;
import com.pmart.pmartpaymentserv.exceptions.PaymentErrorCode;
import com.pmart.pmartpaymentserv.exceptions.PaymentProcessingException;
import com.pmart.pmartpaymentserv.paymentgateways.PaymentGateway;
import com.pmart.pmartpaymentserv.paymentgateways.PaymentGatewayFactory;
import com.pmart.pmartpaymentserv.services.PaymentService;
import com.stripe.exception.StripeException;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/payments/v1")
public class PaymentController {
    ///
    private PaymentService paymentService;

    public PaymentController( PaymentService paymentService) {
        this.paymentService = paymentService;
    }
    @PostMapping("/initiate")
    public String initiatePayment(@RequestParam String gateway,
                                  @RequestBody PaymentRequestDTO paymentRequest) {
        return paymentService.generatePaymentLink(gateway, paymentRequest);
    }
}
    /*
      Note that : If something fails that’s not gateway-specific (e.g., misconfiguration, network issues, coding errors),
      then we will still wrap it in a unified PaymentProcessingException with a generic code.
      Core Principle:
      1) Never leak third-party exceptions directly to the controller or API layer.
        2) The controller should never directly call other services.The service layer (in this case, PaymentServiceImpl)
            is responsible for all business logic — including inter-service communication.This makes logic
             to be reused across multiple controllers if needed in future.It makes unit testing easier and
             separation of concerns clearer.
    */
