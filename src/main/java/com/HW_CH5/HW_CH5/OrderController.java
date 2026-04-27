package com.HW_CH5.HW_CH5;

import org.springframework.web.bind.annotation.*;
import org.springframework.web.client.RestTemplate;

@RestController
@RequestMapping("/order")
public class OrderController {

    @GetMapping("/create/{id}")
    public String createOrder(@PathVariable String id) {
        RestTemplate restTemplate = new RestTemplate();
        try {
            Product product = restTemplate.getForObject("http://localhost:8080/inventory/"+id,Product.class);
            
            if (product != null) {
                return "order confirmed for : " + product.name + " - price: " + product.price;
            } else {
                return "product is not found";
            }
        } catch (Exception e) {
            return "connection error, make sure the application is running";
        }
    }
}