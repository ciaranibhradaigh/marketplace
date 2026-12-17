//package com.example.marketplace.controller;
//import com.example.marketplace.model.Product;
//import com.example.marketplace.repository.ProductRepository;
//import org.springframework.stereotype.Controller;
//import org.springframework.web.bind.annotation.GetMapping;
//
//@Controller
//public class TestController {
//    private final ProductRepository productRepository;
//
//    public TestController(ProductRepository productRepository) {
//        this.productRepository = productRepository;
//    }
//
//    @GetMapping("/test")
//    public String testDatabase() {
//
//        Product p = new Product(1, "Ginger Cat", 'M', 2, 50);
//        productRepository.save(p);
//        return "test";
//    }
//}