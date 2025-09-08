package com.example.Ekart_Product.controller;


import com.example.Ekart_Product.model.Product;
import com.example.Ekart_Product.service.ProductService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import org.springframework.security.core.Authentication;


import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/product")
public class ProductController {
    @Autowired
    ProductService productService;

    @GetMapping
    public List<Product> getAllProduct(Authentication authentication){
        String username = authentication.getName();
        return productService.getAllProducts();
    }

    @GetMapping("/{productid}")
    public Optional<Product> getProductById(@PathVariable("productid") int productid,Authentication authentication){
        String username = authentication.getName();
        return productService.getProductById(productid);
    }

    @PostMapping
    public Product addProduct(@RequestBody Product product,Authentication authentication){
        String username = authentication.getName();
        return productService.createProduct(product);
    }

    @PutMapping("/{productid}")
    public Product updateProduct(@PathVariable("productid") int productid,@RequestBody Product p,Authentication authentication){
        String username = authentication.getName();
        return productService.updateProduct(productid,p);
    }

    @DeleteMapping("/{productid}")
    public void deleteProduct(@PathVariable("productid") int productid,Authentication authentication){
        String username = authentication.getName();
        productService.deleteProduct(productid);
    }
}
