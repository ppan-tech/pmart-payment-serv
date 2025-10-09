package com.pmart.pmartpaymentserv.services;

import com.pmart.pmartpaymentserv.dtos.PaymentRequestDTO;
import org.springframework.web.bind.annotation.RequestBody;

public interface PaymentService {
    String generatePaymentLink(String gateway,
                               PaymentRequestDTO paymentRequest);
}