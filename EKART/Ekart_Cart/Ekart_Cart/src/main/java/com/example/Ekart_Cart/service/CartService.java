package com.example.Ekart_Cart.service;

import com.example.Ekart_Cart.dao.CartRepo;
import com.example.Ekart_Cart.dto.Product;
import com.example.Ekart_Cart.model.Cart;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.util.List;
import java.util.Optional;

@Service
public class CartService {
    
    @Autowired
    CartRepo cartRepo;

    @Autowired
    RestTemplate restTemplate;
    
    public List<Cart> getAllCart() {
        return cartRepo.findAll();
    }

    public Optional<Cart> getCartByid(int cartid) {
        return cartRepo.findById(cartid);
    }
    
    public Cart createCart(Cart cart) {
        Product product = restTemplate.getForObject("http://localhost:8081/product/{productid}" , Product.class,cart.getProductid());
        
        if (product == null){
            throw new RuntimeException("Product not found");
        }
        
        cart.setTotalprice(product.getPricce()*cart.getQuantity());
        
        Cart savedCart = cartRepo.save(cart);
        savedCart.setProduct(product);
        return savedCart;
    }


    public Cart updateCart(Cart cart, int cartid) {
        Cart found=cartRepo.findById(cartid).orElse(null);

        found.setQuantity(cart.getQuantity());
        found.setProductid(cart.getProductid());

        Product product=restTemplate.getForObject("http://localhost:8081/product/{productid}" ,  Product.class ,found.getProductid());

        if (product == null) {
            throw new RuntimeException("Product not found!");
        }

        found.setTotalprice(product.getPricce()*found.getQuantity());

        Cart savedCart = cartRepo.save(found);
        savedCart.setProduct(product);
        return savedCart;
    }

    public void delById(int cartid) {
        cartRepo.deleteById(cartid);
    }
}
