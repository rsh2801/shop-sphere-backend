package com.example.foodapi.Controller;

import com.example.foodapi.io.OrderRequest;
import com.example.foodapi.io.OrderResponse;
import com.example.foodapi.service.OrderService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@RestController
@RequestMapping("/api/orders")
public class OrderController {
    @Autowired
    OrderService service;

    @PostMapping
    public OrderResponse createOrder(@RequestBody OrderRequest request) {
        if (request.getItems() == null || request.getItems().isEmpty()) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Order items cannot be empty");
        }
        return service.createOrder(request);
    }

    @GetMapping
    public List<OrderResponse> getAllOrders() {
        return service.getAllOrders();
    }

    @GetMapping("/my-orders")
    public List<OrderResponse> getMyOrders() {
        return service.getOrdersByUserId();
    }

    @PutMapping("/{orderId}/fulfill")
    public OrderResponse fulfillOrder(@PathVariable String orderId) {
        return service.fulfillOrder(orderId);
    }
}
