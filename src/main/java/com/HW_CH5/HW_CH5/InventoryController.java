package com.HW_CH5.HW_CH5;

import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/inventory")
public class InventoryController {
    @GetMapping("/{id}")
    public Product getProduct(@PathVariable String id) {
        return new Product(id, "msi Laptop", 1205.0, 14);
    }
}