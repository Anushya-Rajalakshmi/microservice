package com.example.Real_Cart.service;

import com.example.Real_Cart.client.BookClient;
//import com.example.Real_Cart.client.UserClient;
import com.example.Real_Cart.dao.CartRepo;
import com.example.Real_Cart.model.Cart;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class CartService {

    @Autowired
    CartRepo cartRepo;

    @Autowired
    BookClient bookClient;

//    @Autowired
//    UserClient userClient;

    public List<Cart> getAllCart() {
        List<Cart> carts = cartRepo.findAll();
        carts.forEach(this::enrichCart);
        return carts;
    }

    public Optional<Cart> getCartbyId(int cartid) {
        Optional<Cart> cartOpt = cartRepo.findById(cartid);
        cartOpt.ifPresent(this::enrichCart);
        return cartOpt;
    }

    public Cart createCart(Cart cart) {
        BookClient.BookResponse book = bookClient.getBookById(cart.getBookid());
//        UserClient.UserResponse user = userClient.getUserById(cart.getUserid());

        cart.setTotalprice(cart.getQuantity() * book.getPrice());
        cart.setBookDetail(book);
//        cart.setUserDetail(user);

        return cartRepo.save(cart);
    }

    public void deleteCart(int cartid) {
        cartRepo.deleteById(cartid);
    }

    private void enrichCart(Cart cart) {
        BookClient.BookResponse book = bookClient.getBookById(cart.getBookid());
//        UserClient.UserResponse user = userClient.getUserById(cart.getUserid());
        cart.setBookDetail(book);
//        cart.setUserDetail(user);
    }
}
