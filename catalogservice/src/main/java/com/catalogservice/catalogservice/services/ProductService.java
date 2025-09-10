/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.catalogservice.catalogservice.services;

import com.catalogservice.catalogservice.models.Product;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import com.catalogservice.catalogservice.repositories.ProductRepository;
import org.springframework.stereotype.Service;

/**
 *
 * @author Ahmed
 */
@Service
public class ProductService {

    @Autowired
    private ProductRepository productRepository;

    public List<Product> getAllProducts() {
        return this.productRepository.findAll();
    }

    public Product getProductById(Long id) {
        return this.productRepository.findById(id).get();
    }

    public Product addProduct(Product product) {
        return this.productRepository.save(product);
    }

}
