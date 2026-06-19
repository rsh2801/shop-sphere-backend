package com.example.foodapi.service;

import com.example.foodapi.io.OrderRequest;
import com.example.foodapi.io.OrderResponse;

import java.util.List;

public interface OrderService {
    OrderResponse createOrder(OrderRequest request);
    List<OrderResponse> getAllOrders();
    OrderResponse fulfillOrder(String orderId);
    List<OrderResponse> getOrdersByUserId();
}
