
package org.creatorstore.merchstore.entities;

import jakarta.persistence.*;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.*;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

@Entity
@Table(name = "orders")
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class Order {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "Customer name is required")
    @Column(name = "customer_name", nullable = false)
    private String customerName;

    @NotBlank(message = "Customer email is required")
    @Column(name = "customer_email", nullable = false)
    private String customerEmail;

    @NotNull(message = "Total amount is required")
    @DecimalMin(value = "0.0", inclusive = false,
            message = "Total amount must be greater than zero")
    @Column(name = "total_amount", nullable = false)
    private BigDecimal totalAmount;

    @NotBlank(message = "Order status is required")
    @Column(nullable = false)
    private String status;

    @OneToMany(mappedBy = "order")
    private List<OrderItems> orderItems;

    @Column(name = "orderDate", nullable = false)
    private LocalDateTime orderDate;


    @PrePersist
    public void prePersist() {
        this.orderDate = LocalDateTime.now();
    }
}