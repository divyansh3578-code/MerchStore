package org.creatorstore.merchstore.services;

import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.creatorstore.merchstore.dto.OrderItemRequest;
import org.creatorstore.merchstore.dto.OrderRequest;
import org.creatorstore.merchstore.entities.Order;
import org.creatorstore.merchstore.entities.OrderItems;
import org.creatorstore.merchstore.entities.Product;
import org.creatorstore.merchstore.repositories.OrderRepository;
import org.creatorstore.merchstore.repositories.ProductRepository;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

@Service
@RequiredArgsConstructor
public class OrderService {

    private final OrderRepository orderRepository;
    private final ProductRepository productRepository;

    @Transactional
    public Order createOrder(OrderRequest orderRequest) {

        List<OrderItems> orderItems = new ArrayList<>();
        BigDecimal totalPrice = BigDecimal.ZERO;

        // Create the order
        Order order = new Order();

        order.setCustomerName(orderRequest.getCustomerName());
        order.setCustomerEmail(orderRequest.getCustomerEmail());
        order.setStatus("CONFIRMED");

        // Process each item
        for (OrderItemRequest itemRequest : orderRequest.getItems()) {

            Product product = productRepository.findById(itemRequest.getProductId())
                    .orElseThrow(() ->
                            new RuntimeException("Product not found with id "
                                    + itemRequest.getProductId()));

            // Check stock availability
            if (product.getStockQuantity() < itemRequest.getQuantity()) {
                throw new RuntimeException(
                        "Not enough stock for product: " + product.getName());
            }

            // Calculate item price
            BigDecimal priceOfItem = product.getPrice()
                    .multiply(BigDecimal.valueOf(itemRequest.getQuantity()));

            totalPrice = totalPrice.add(priceOfItem);

            // Update stock
            product.setStockQuantity(
                    product.getStockQuantity() - itemRequest.getQuantity());

            // Create order item
            OrderItems orderItem = OrderItems.builder()
                    .order(order)
                    .product(product)
                    .quantity(itemRequest.getQuantity())
                    .priceAtPurchase(product.getPrice())
                    .build();

            orderItems.add(orderItem);
        }

        // Attach items and total to order
        order.setTotalPrice(totalPrice);
        order.setOrderItems(orderItems);

        // Persist the order
        return orderRepository.save(order);
    }
}