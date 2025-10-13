package com.pmart.pmartpaymentserv.controllers;

import lombok.Getter;
import org.slf4j.LoggerFactory;
import org.slf4j.Logger;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/payments/v1")
public class StripeWebhookController {

    private Logger logger = LoggerFactory.getLogger(StripeWebhookController.class);

    @GetMapping("/stripeWebhook")
    public String webhook()
    {
        logger.info("Received webhook call from Payment Gateway" );
        return "webhook called";
    }

}