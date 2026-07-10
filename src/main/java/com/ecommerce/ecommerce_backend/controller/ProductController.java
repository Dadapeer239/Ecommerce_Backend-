package com.ecommerce.ecommerce_backend.controller;

import com.ecommerce.ecommerce_backend.entity.Product;
import com.ecommerce.ecommerce_backend.service.ProductService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController                         // combines @Controller + @ResponseBody -> returns JSON directly
@RequestMapping("/api/products")        // base URL path for all methods in this class
@CrossOrigin(origins = "http://localhost:3000")  // allows React (running on port 3000) to call this API
public class ProductController {

    @Autowired
    private ProductService productService;

    @GetMapping                          // handles GET http://localhost:8080/api/products
    public List<Product> getAllProducts() {
        return productService.getAllProducts();
    }

    @GetMapping("/{id}")                 // handles GET http://localhost:8080/api/products/1
    public Optional<Product> getProductById(@PathVariable Integer id) {
        return productService.getProductById(id);
    }

    @PostMapping                         // handles POST http://localhost:8080/api/products
    public Product addProduct(@RequestBody Product product) {
        return productService.addProduct(product);
    }
}