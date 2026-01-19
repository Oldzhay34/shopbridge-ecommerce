package com.example.model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;

@Entity
@Table(name = "returns")
public class Return {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "order_id", nullable = false)
    @JsonIgnore
    private Order order;

    @ManyToOne
    @JoinColumn(name = "buyer_id", nullable = false)
    @JsonIgnore
    private Buyer buyer;

    private String reason;
    private String status;


    public Return() {}


    public Long getId() { return id; }
    public Order getOrder() { return order; }
    public Buyer getBuyer() { return buyer; }
    public String getReason() { return reason; }
    public String getStatus() { return status; }
    public void setId(Long id) { this.id = id; }
    public void setOrder(Order order) { this.order = order; }
    public void setBuyer(Buyer buyer) { this.buyer = buyer; }
    public void setReason(String reason) { this.reason = reason; }
    public void setStatus(String status) { this.status = status; }

}
