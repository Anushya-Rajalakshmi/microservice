package com.example.Ekart_Product.service;

import com.example.Ekart_Product.dao.ProductRepo;
import com.example.Ekart_Product.model.Product;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ProductService {

    @Autowired
    ProductRepo productRepo;

    public List<Product> getAllProducts() {
        return productRepo.findAll();
    }

    public Optional<Product> getProductById(int productid) {
        return productRepo.findById(productid);
    }

    public Product createProduct(Product product) {
        return productRepo.save(product);
    }

    public Product updateProduct(int productid, Product p) {
        Product found=productRepo.findById(productid).orElse(null);
        if(found==null) return null;
        found.setProductname(p.getProductname());
        found.setPricce(p.getPricce());

        return productRepo.save(found);
    }

    public void deleteProduct(int productid) {
        productRepo.deleteById(productid);
    }
}
