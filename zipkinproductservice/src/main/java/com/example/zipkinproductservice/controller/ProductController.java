package com.example.zipkinproductservice.controller;
 
import com.example.zipkinproductservice.model.Product;
import com.example.zipkinproductservice.service.ProductService;
import org.springframework.web.bind.annotation.*;
 
import java.util.List;
 
@RestController
@RequestMapping("/products")
public class ProductController {
 
    private final ProductService productService;
 
    public ProductController(ProductService productService) {
        this.productService = productService;
    }
 
    @GetMapping
    public List<Product> getProducts() {
        return productService.getAllProducts();
    }
 
    @GetMapping("/{id}")
    public Product getProductById(@PathVariable Long id) {
        return productService.getProductById(id);
    }
}