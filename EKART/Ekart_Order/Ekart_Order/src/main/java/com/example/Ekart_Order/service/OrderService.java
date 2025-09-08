package com.example.Ekart_Order.service;

import com.example.Ekart_Order.dao.OrderRepo;
import com.example.Ekart_Order.dto.Cart;
import com.example.Ekart_Order.model.Orderss;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;

import java.util.List;
import java.util.Optional;

@Service
public class OrderService {

    @Autowired
    OrderRepo orderRepo;

    @Autowired
    WebClient webClient;


    //--------------------------------------------

    public List<Orderss> getALlOrder() {
        return orderRepo.findAll();
    }

    //---------------------------------------------

    public Optional<Orderss> getOrderById(int orderid) {
        return orderRepo.findById(orderid);
    }

    //-----------------------------------------------

    public Orderss createOrder(Orderss orderss) {

        Cart cart = webClient.get()
                .uri("http://localhost:8082/cart/{cartid}", orderss.getCartid())
                .retrieve()
                .bodyToMono(Cart.class)
                .block();

        if (cart == null) {
            throw new RuntimeException("Cart not found with id: " + orderss.getCartid());
        }
        orderss.setTotalprice(cart.getTotalprice());

        return orderRepo.save(orderss);
    }


    //----------------------------------------------------

    public void delOrderById(int orderid) {
        orderRepo.deleteById(orderid);
    }

}
