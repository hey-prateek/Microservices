package com.example.payment_service.paymentController;

import jakarta.ws.rs.Path;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/payment-service")
public class paymentController {

    @GetMapping("/payAmount/{price}")
    public String payNow(@PathVariable int price)
    {
        return "payment done for "+price+" amount";
    }
}