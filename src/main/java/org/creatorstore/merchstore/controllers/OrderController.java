package org.creatorstore.merchstore.controllers;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.creatorstore.merchstore.dto.OrderRequest;
import org.creatorstore.merchstore.entities.Order;
import org.creatorstore.merchstore.repositories.OrderRepository;
import org.creatorstore.merchstore.services.OrderService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/orders")
@RequiredArgsConstructor
public class OrderController {

    private final OrderService orderService;
    private final OrderRepository orderRepository;

    @PostMapping
    public Order createOrder(
            @Valid @RequestBody OrderRequest orderRequest) {

        return orderService.createOrder(orderRequest);
    }

    //get all orders

    //get order by id
    public List<Order> getAllOrders() {
        return orderRepository.findAll();
    }

    public Order getOrderById(Long id) {
        return orderRepository.findById(id)
                .orElseThrow(() ->
                        new RuntimeException("Order not found with id: " + id));
    }
}