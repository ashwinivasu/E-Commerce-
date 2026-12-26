package com.example.ecommerce.service;

import com.example.ecommerce.entity.*;
import com.example.ecommerce.repository.*;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;
import java.math.BigDecimal;
import java.util.List;

@Service
public class ShopService {
    private final ProductRepository products;
    private final CartItemRepository cartItems;
    private final PurchaseOrderRepository orders;
    public ShopService(ProductRepository products, CartItemRepository cartItems, PurchaseOrderRepository orders){this.products=products;this.cartItems=cartItems;this.orders=orders;}

    public List<Product> products(){return products.findAll();}
    public Product product(Long id){return products.findById(id).orElseThrow(()->new ResponseStatusException(HttpStatus.NOT_FOUND,"Product not found"));}
    public PurchaseOrder order(Long id){return orders.findById(id).orElseThrow(()->new ResponseStatusException(HttpStatus.NOT_FOUND,"Order not found"));}
    public List<CartItem> cart(String cartId){return cartItems.findByCartId(cartId);}

    @Transactional
    public CartItem add(String cartId, Long productId, int quantity){
        if(quantity<1) throw new ResponseStatusException(HttpStatus.BAD_REQUEST,"Quantity must be at least 1");
        Product product=product(productId);
        CartItem item=cartItems.findByCartIdAndProductId(cartId,productId).orElseGet(()->new CartItem(cartId,product,0));
        int updated=item.getQuantity()+quantity;
        if(updated>product.getStock()) throw new ResponseStatusException(HttpStatus.CONFLICT,"Requested quantity exceeds available stock");
        item.setQuantity(updated); return cartItems.save(item);
    }

    @Transactional
    public void remove(String cartId, Long productId){cartItems.deleteByCartIdAndProductId(cartId,productId);}

    @Transactional
    public PurchaseOrder checkout(String cartId, Boolean paymentApproved){
        List<CartItem> items=cartItems.findByCartId(cartId);
        if(items.isEmpty()) throw new ResponseStatusException(HttpStatus.BAD_REQUEST,"Cart is empty");
        if(!Boolean.TRUE.equals(paymentApproved)) throw new ResponseStatusException(HttpStatus.PAYMENT_REQUIRED,"Simulated payment was declined");
        BigDecimal total=BigDecimal.ZERO;
        for(CartItem item:items){
            Product product=product(item.getProduct().getId());
            if(item.getQuantity()>product.getStock()) throw new ResponseStatusException(HttpStatus.CONFLICT,"Insufficient stock for "+product.getName());
            total=total.add(product.getPrice().multiply(BigDecimal.valueOf(item.getQuantity())));
        }
        PurchaseOrder order=new PurchaseOrder(cartId,total);
        for(CartItem item:items){
            Product product=product(item.getProduct().getId());
            product.setStock(product.getStock()-item.getQuantity());
            order.addItem(new OrderLine(product.getId(),product.getName(),item.getQuantity(),product.getPrice()));
        }
        PurchaseOrder saved=orders.save(order);
        cartItems.deleteByCartId(cartId);
        return saved;
    }
}
