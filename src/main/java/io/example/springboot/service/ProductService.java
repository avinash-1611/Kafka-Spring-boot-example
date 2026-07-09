package io.example.springboot.service;

import io.example.springboot.dto.Product;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class ProductService {

    List<Product> productList=new ArrayList<>();

    public void saveData(Product product){
        productList.add(product);
    }

    public List<Product> getAllProducts() {
        return productList;
    }
}
