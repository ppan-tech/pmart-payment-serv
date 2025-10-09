package com.pmart.pmartpaymentserv.controllers;

import com.pmart.pmartpaymentserv.dtos.PaymentRequestDTO;
import com.pmart.pmartpaymentserv.paymentgateways.PaymentGatewayFactory;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/payments/v1")
public class PaymentController {
    private final PaymentGatewayFactory factory;

    public PaymentController(PaymentGatewayFactory factory) {
        this.factory = factory;
    }

    @PostMapping("/initiate")
    public String initiatePayment(@RequestParam String gateway,
                                  @RequestBody PaymentRequestDTO paymentRequest){
        return "Payment link for order " + paymentRequest.getOrderId();
    }
}
