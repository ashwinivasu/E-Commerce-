package com.example.ecommerce.entity;

import jakarta.persistence.*;

@Entity @Table(uniqueConstraints = @UniqueConstraint(columnNames = {"cart_id", "product_id"}))
public class CartItem {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY) private Long id;
    @Column(nullable = false) private String cartId;
    @ManyToOne(optional = false) private Product product;
    @Column(nullable = false) private int quantity;
    protected CartItem() {}
    public CartItem(String cartId, Product product, int quantity){this.cartId=cartId;this.product=product;this.quantity=quantity;}
    public Long getId(){return id;} public String getCartId(){return cartId;} public Product getProduct(){return product;} public int getQuantity(){return quantity;}
    public void setQuantity(int quantity){this.quantity=quantity;}
}
