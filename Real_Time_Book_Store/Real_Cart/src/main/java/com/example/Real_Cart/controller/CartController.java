package com.example.Real_Cart.controller;

import com.example.Real_Cart.model.Cart;
import com.example.Real_Cart.service.CartService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/cart")
public class CartController {

    @Autowired
    CartService cartService;

    @GetMapping("/all")
    public List<Cart> getAllCart(){
        return cartService.getAllCart();
    }

    @GetMapping("/{cartid}")
    public Optional<Cart> getCartById(@PathVariable("cartid") int cartid){
        return cartService.getCartbyId(cartid);
    }

    @PostMapping("/add")
    public String createCart(@RequestBody Cart cart){
         cartService.createCart(cart);
         return "Cart added";
    }

    @DeleteMapping("/{cartid}")
    public String deleteCart(@PathVariable("cartid") int cartid){
        cartService.deleteCart(cartid);
        return "Cart deleted";
    }
}
