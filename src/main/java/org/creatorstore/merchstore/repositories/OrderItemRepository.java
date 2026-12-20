package org.creatorstore.merchstore.repositories;

import org.creatorstore.merchstore.entities.OrderItems;
import org.springframework.data.jpa.repository.JpaRepository;

public interface OrderItemRepository
        extends JpaRepository<OrderItems, Long> {
}