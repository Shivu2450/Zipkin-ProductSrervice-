package com.example.zipkinproductservice.service;
 
import com.example.zipkinproductservice.model.Product;

import org.springframework.stereotype.Service;
 
import java.util.List;
 
@Service

public class ProductService {
 
    public List<Product> getAllProducts() {

        return List.of(

                new Product(1L, "Laptop", 70000.00),

                new Product(2L, "Phone", 40000.00)

        );

    }
 
    public Product getProductById(Long id) {

        simulateProcessing(); // Adds some processing time to see in Zipkin

        return new Product(id, "Sample Product", 500.00);

    }
 
    private void simulateProcessing() {

        try {

            Thread.sleep(200);

        } catch (InterruptedException e) {

            Thread.currentThread().interrupt();

        }

    }

}

 