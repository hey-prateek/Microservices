package com.example.order_service.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.client.RestTemplate;

@RestController
@RequestMapping("/orders")
public class orderController {

    @Autowired
    public RestTemplate restTemplate;

    @GetMapping("/amazon-payment/{price}")
    public String invokePaymentService(@PathVariable int price)
    {
        String url = "http://PAYMENT-SERVICE/payment-service/payAmount/"+price;
        return restTemplate.getForObject(url, String.class);
    }
}
