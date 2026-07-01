package com.management.product.controller;

import com.management.product.entity.Product;
import com.management.product.service.ProductService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController()
@RequestMapping("/products")
public class ProductController {

    @Autowired
    private ProductService productService;

    @GetMapping("/")
    public List<Product> getProducts() {
        return productService.getProducts();
    }

    @GetMapping("/getById")
    public Product getProductById(@RequestParam int id) {
        return productService.getProductById(id);
    }


    @PostMapping("/")
    public Product addProduct(@RequestBody Product product) {
        return productService.addProduct(product);
    }

    @DeleteMapping("/")
    public void deleteProductById(@RequestParam int id) {
        productService.deleteProductById(id);
    }
}
