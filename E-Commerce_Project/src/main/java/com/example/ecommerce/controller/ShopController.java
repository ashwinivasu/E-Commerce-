package com.example.ecommerce.controller;

import com.example.ecommerce.entity.*;
import com.example.ecommerce.service.ShopService;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController @RequestMapping("/api")
public class ShopController {
    private final ShopService shop;
    public ShopController(ShopService shop){this.shop=shop;}

    @GetMapping("/products") public List<Product> products(){return shop.products();}
    @GetMapping("/products/{id}") public Product product(@PathVariable Long id){return shop.product(id);}
    @GetMapping("/orders/{id}") public PurchaseOrder order(@PathVariable Long id){return shop.order(id);}
    @GetMapping("/cart/{cartId}") public List<CartItem> cart(@PathVariable String cartId){return shop.cart(cartId);}
    @PostMapping("/cart/{cartId}/items") @ResponseStatus(HttpStatus.CREATED)
    public CartItem add(@PathVariable String cartId,@Valid @RequestBody AddItemRequest request){return shop.add(cartId,request.productId(),request.quantity());}
    @DeleteMapping("/cart/{cartId}/items/{productId}") @ResponseStatus(HttpStatus.NO_CONTENT)
    public void remove(@PathVariable String cartId,@PathVariable Long productId){shop.remove(cartId,productId);}
    @PostMapping("/cart/{cartId}/checkout") @ResponseStatus(HttpStatus.CREATED)
    public PurchaseOrder checkout(@PathVariable String cartId,@Valid @RequestBody CheckoutRequest request){return shop.checkout(cartId,request.paymentApproved());}

    public record AddItemRequest(@NotNull @Positive Long productId, @Positive int quantity) {}
    public record CheckoutRequest(@NotNull Boolean paymentApproved) {}
}
