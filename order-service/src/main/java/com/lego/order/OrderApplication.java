package com.lego.order;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.web.bind.annotation.*;

@SpringBootApplication
@RestController
public class OrderApplication {

    public static void main(String[] args) {
        SpringApplication.run(OrderApplication.class, args);
    }

    @GetMapping("/")
    public String health() {
        return "order-service: ok";
    }

    @PostMapping("/orders")
    public Object createOrder(@RequestBody Object payload) {
        return java.util.Map.of("orderId", "abc123", "status", "PENDING");
    }
}
