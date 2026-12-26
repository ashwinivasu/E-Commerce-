package com.example.ecommerce.config;

import com.example.ecommerce.entity.Product;
import com.example.ecommerce.repository.ProductRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import java.math.BigDecimal;
import java.util.List;

@Configuration
public class DataSeeder {
    @Bean CommandLineRunner seedProducts(ProductRepository products){
        return args->{
            List<Product> catalog=List.of(
                new Product("Wireless Headphones","Comfortable over-ear headphones with clear sound.",new BigDecimal("4999.00"),25),
                new Product("Everyday Backpack","Water-resistant 20L backpack for daily use.",new BigDecimal("2499.00"),40),
                new Product("Insulated Bottle","Stainless steel bottle that keeps drinks cold.",new BigDecimal("999.00"),60),
                new Product("Sculpted Desk Lamp","A warm, focused glow for slow evenings and good work.",new BigDecimal("1499.00"),18),
                new Product("Sunday Planter","A softly textured ceramic home for your favorite little green.",new BigDecimal("799.00"),32),
                new Product("Daily Notes Journal","A linen-touch notebook for lists, sketches, and bright ideas.",new BigDecimal("449.00"),50)
            );
            for(Product product:catalog){
                if(!products.existsByName(product.getName())) products.save(product);
            }
        };
    }
}
