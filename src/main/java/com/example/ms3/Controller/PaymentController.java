package com.example.ms3.Controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class PaymentController {
    @GetMapping("/payments")
    public String getPayments(){
        return "payment service is running on port 8083";
    }
}
