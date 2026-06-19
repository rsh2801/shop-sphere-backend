package com.example.foodapi.io;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.HashMap;
import java.util.Map;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class OrderRequest {
    private Map<String, Integer> items = new HashMap<>();
    private String customerName;
    private String customerEmail;
    private String address;
    private String city;
    private String pincode;
    private String paymentMethod;
    private double subtotal;
    private double shipping;
    private double tax;
    private double total;
}
