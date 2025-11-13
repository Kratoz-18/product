package com.kratoz.simpeWebApp.controller;

import com.kratoz.simpeWebApp.model.Product;
import com.kratoz.simpeWebApp.service.ProductService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

import java.util.List;
@RestController
@RequestMapping("/products")
public class ProductController {
    @Autowired
    ProductService service;
    @GetMapping
    public List<Product> getProduct(){
        return service.getProduct();
    }
   @GetMapping("/{prodId}")
    public Product getProductById(@PathVariable  int prodId){
        return service.getProductById(prodId);
    }
    @PostMapping ("/products")
    public void addProduct(@RequestBody Product prod){
        service.addProduct(prod);
    }

}
