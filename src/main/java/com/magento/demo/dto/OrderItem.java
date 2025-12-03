package com.magento.demo.dto;

import lombok.Data;

@Data
public class OrderItem {
    private String sku;
    private int quantity;
}
