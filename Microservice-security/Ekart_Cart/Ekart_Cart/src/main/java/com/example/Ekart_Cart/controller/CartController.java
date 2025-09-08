package com.example.Ekart_Cart.controller;

import com.example.Ekart_Cart.model.Cart;
import com.example.Ekart_Cart.service.CartService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/cart")
public class CartController {

    @Autowired
    CartService cartService;

    @GetMapping
    public List<Cart> getAllCart(Authentication authentication){
        String username = authentication.getName();
        return cartService.getAllCart();
    }

    @GetMapping("/{cartid}")
    public Optional<Cart> getCartById(@PathVariable("cartid") int cartid,Authentication authentication){
        String username = authentication.getName();
        return cartService.getCartByid(cartid);
    }

    @PostMapping
    public Cart createCart(@RequestBody Cart cart,Authentication authentication){
        String username = authentication.getName();
        return cartService.createCart(cart);
    }

    @PutMapping("/{cartid}")
    public Cart updateCart(@RequestBody Cart cart, @PathVariable("cartid") int cartid,Authentication authentication){
        String username = authentication.getName();
        return cartService.updateCart(cart, cartid);
    }

    @DeleteMapping("/{cartid}")
    public void deleteByID(@PathVariable("cartid") int cartid,Authentication authentication){
        String username = authentication.getName();
        cartService.delById(cartid);
    }
}
