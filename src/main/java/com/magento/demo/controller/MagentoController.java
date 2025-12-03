package com.magento.demo.controller;


import com.magento.demo.dto.OrderRequest;
import com.magento.demo.service.MagentoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api")
public class MagentoController {

    @Autowired
    private MagentoService magentoService;

    @PostMapping("/orders")
    public ResponseEntity<String> createOrder(@RequestBody OrderRequest orderRequest) {
        String response = magentoService.createOrder(orderRequest);
        return ResponseEntity.ok(response);
    }

    @GetMapping("/orders/{id}")
    public ResponseEntity<String> getOrder(@PathVariable String id) {
        String response = magentoService.getOrder(id);
        return ResponseEntity.ok(response);
    }
}

