package com.scaffold.template.entities;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.OneToOne;
import lombok.Data;

import java.time.LocalDateTime;

@Entity
@Data
public class Shipment {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String destinationAddress;
    private String trackingNumber;
    private String status; // PREPARING, IN_TRANSIT, DELIVERED
    private LocalDateTime shipmentDate;
    private LocalDateTime deliveryDate;

    @OneToOne
    @JoinColumn(name = "order_id")
    private Order order;
}
