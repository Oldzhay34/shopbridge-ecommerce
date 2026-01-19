package com.example.model;

import jakarta.persistence.*;

@Entity
@Table(name = "ship")
public class Ship {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @OneToOne
    @JoinColumn(name = "order_id", nullable = false, unique = true)
    private Order order;

    @ManyToOne
    @JoinColumn(name = "buyer_id", nullable = false)
    private Buyer buyer;

    // 🔥 DB’DE VAR → ENTITY’DE YOKTU
    @Column(name = "delivery_status")
    private String deliveryStatus;

    @Column(name = "courier_company")
    private String courierCompany;

    @Column(name = "estimated_delivery")
    private String estimatedDelivery;


    public Long getId() {
        return id;
    }

    public Order getOrder() {
        return order;
    }

    public Buyer getBuyer() {
        return buyer;
    }

    public String getDeliveryStatus() {
        return deliveryStatus;
    }

    public String getCourierCompany() {
        return courierCompany;
    }

    public String getEstimatedDelivery() {
        return estimatedDelivery;
    }

    public void setOrder(Order order) {
        this.order = order;
    }

    public void setBuyer(Buyer buyer) {
        this.buyer = buyer;
    }

    public void setDeliveryStatus(String deliveryStatus) {
        this.deliveryStatus = deliveryStatus;
    }

    public void setCourierCompany(String courierCompany) {
        this.courierCompany = courierCompany;
    }

    public void setEstimatedDelivery(String estimatedDelivery) {
        this.estimatedDelivery = estimatedDelivery;
    }


}
