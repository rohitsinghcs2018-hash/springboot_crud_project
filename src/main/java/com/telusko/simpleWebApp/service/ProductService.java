package com.telusko.simpleWebApp.service;

import com.telusko.simpleWebApp.model.Product;
import com.telusko.simpleWebApp.repository.ProductRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProductService {

    @Autowired
    ProductRepo productRepo;

    public List<Product> getAllProducts() {
        return productRepo.findAll()         ;
    }

    public Product getProductById(int productId) {
        return productRepo.findById(productId).orElse(new Product(0, "Not Found", 0));
    }

    public String addProduct(Product product) {
        return productRepo.save(product).toString();
    }
    public String updateProduct(int id, Product product) {
        return productRepo.save(product).toString();
    }
    public void deleteProduct(int id) {
        productRepo.deleteById(id);
    }
}

