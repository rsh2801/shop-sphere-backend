package com.example.foodapi.entity;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.Map;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
@Document(collection = "orders")
public class OrderEntity {
    @Id
    private String id;
    private String userId;
    private Map<String, Integer> items = new HashMap<>();
    private String customerName;
    private String customerEmail;
    private String address;
    private String city;
    private String pincode;
    private String paymentMethod;
    private String status; // PENDING, FULFILLED, CANCELLED
    private double subtotal;
    private double shipping;
    private double tax;
    private double total;
    private LocalDateTime orderDate;
}
