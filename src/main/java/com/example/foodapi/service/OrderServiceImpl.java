package com.example.foodapi.service;

import com.example.foodapi.entity.OrderEntity;
import com.example.foodapi.io.OrderRequest;
import com.example.foodapi.io.OrderResponse;
import com.example.foodapi.repository.OrderRepository;
import lombok.AllArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

@Service
@AllArgsConstructor
public class OrderServiceImpl implements OrderService {
    @Autowired
    OrderRepository repository;
    @Autowired
    UserService userService;

    @Override
    public OrderResponse createOrder(OrderRequest request) {
        String loggedInUserId = userService.getLoggedUser();
        
        OrderEntity entity = OrderEntity.builder()
                .userId(loggedInUserId)
                .items(request.getItems())
                .customerName(request.getCustomerName())
                .customerEmail(request.getCustomerEmail())
                .address(request.getAddress())
                .city(request.getCity())
                .pincode(request.getPincode())
                .paymentMethod(request.getPaymentMethod())
                .status("PENDING")
                .subtotal(request.getSubtotal())
                .shipping(request.getShipping())
                .tax(request.getTax())
                .total(request.getTotal())
                .orderDate(LocalDateTime.now())
                .build();
        
        entity = repository.save(entity);
        return convertToResponse(entity);
    }

    @Override
    public List<OrderResponse> getAllOrders() {
        List<OrderEntity> orders = repository.findAll();
        return orders.stream()
                .map(this::convertToResponse)
                .collect(Collectors.toList());
    }

    @Override
    public OrderResponse fulfillOrder(String orderId) {
        OrderEntity entity = repository.findById(orderId)
                .orElseThrow(() -> new RuntimeException("Order not found"));
        entity.setStatus("FULFILLED");
        entity = repository.save(entity);
        return convertToResponse(entity);
    }

    @Override
    public List<OrderResponse> getOrdersByUserId() {
        String loggedInUserId = userService.getLoggedUser();
        List<OrderEntity> orders = repository.findByUserId(loggedInUserId);
        return orders.stream()
                .map(this::convertToResponse)
                .collect(Collectors.toList());
    }

    private OrderResponse convertToResponse(OrderEntity entity) {
        return OrderResponse.builder()
                .id(entity.getId())
                .userId(entity.getUserId())
                .items(entity.getItems())
                .customerName(entity.getCustomerName())
                .customerEmail(entity.getCustomerEmail())
                .address(entity.getAddress())
                .city(entity.getCity())
                .pincode(entity.getPincode())
                .paymentMethod(entity.getPaymentMethod())
                .status(entity.getStatus())
                .subtotal(entity.getSubtotal())
                .shipping(entity.getShipping())
                .tax(entity.getTax())
                .total(entity.getTotal())
                .orderDate(entity.getOrderDate())
                .build();
    }
}
