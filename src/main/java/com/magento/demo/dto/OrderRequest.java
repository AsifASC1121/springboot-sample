package com.magento.demo.dto;


import lombok.Data;

import java.util.List;

@Data
public class OrderRequest {
    private String customerEmail;
    private List<OrderItem> items;
}

