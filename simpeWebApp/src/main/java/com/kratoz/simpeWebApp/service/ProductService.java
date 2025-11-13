package com.kratoz.simpeWebApp.service;

import com.kratoz.simpeWebApp.model.Product;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
@Service

public class ProductService {
    List<Product> products = new ArrayList<>(Arrays.asList(
            new Product(101, "iphone", 50000),
            new Product(102, "canon", 70000)
    ));
    public List<Product> getProduct(){
        return products;
    }

    public Product getProductById(int prodId) {
        return products.stream()
                .filter(p -> p.getProdId()== prodId)
                .findFirst().get();
    }

    public void addProduct(Product prod){
        products.add(prod);
    }
}
