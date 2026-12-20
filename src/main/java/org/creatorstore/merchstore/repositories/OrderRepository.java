package org.creatorstore.merchstore.repositories;

import org.creatorstore.merchstore.entities.Order;
import org.springframework.data.jpa.repository.JpaRepository;

public interface OrderRepository extends JpaRepository<Order,Long> {
}
