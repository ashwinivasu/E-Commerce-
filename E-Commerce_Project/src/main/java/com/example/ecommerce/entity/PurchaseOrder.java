package com.example.ecommerce.entity;

import jakarta.persistence.*;
import java.math.BigDecimal;
import java.time.Instant;
import java.util.ArrayList;
import java.util.List;

@Entity @Table(name="purchase_orders")
public class PurchaseOrder {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY) private Long id;
    @Column(nullable=false) private String cartId;
    @Column(nullable=false, precision=10, scale=2) private BigDecimal total;
    @Column(nullable=false) private String status;
    @Column(nullable=false) private Instant createdAt;
    @OneToMany(mappedBy="order", cascade=CascadeType.ALL, orphanRemoval=true) private List<OrderLine> items = new ArrayList<>();
    protected PurchaseOrder() {}
    public PurchaseOrder(String cartId, BigDecimal total){this.cartId=cartId;this.total=total;this.status="PAID";this.createdAt=Instant.now();}
    public void addItem(OrderLine item){items.add(item);item.setOrder(this);}
    public Long getId(){return id;} public String getCartId(){return cartId;} public BigDecimal getTotal(){return total;} public String getStatus(){return status;} public Instant getCreatedAt(){return createdAt;} public List<OrderLine> getItems(){return items;}
}
