package com.example.Real_Order.service;

import com.example.Real_Order.client.UserClient;
import com.example.Real_Order.dao.OrderRepo;
import com.example.Real_Order.model.Ordersss;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class OrderService {

    @Autowired
    OrderRepo orderRepo;

    @Autowired
    UserClient userClient;

    public List<Ordersss> getAllOrders() {
        List<Ordersss> orderssses = orderRepo.findAll();
        orderssses.forEach(this::DetailedCart);
        return orderssses;
    }

    public Optional<Ordersss> getOrderById(int orderid) {
        Optional<Ordersss> ordersssOptional = orderRepo.findById(orderid);
        ordersssOptional.ifPresent(this::DetailedCart);
        return ordersssOptional;
    }

    public void deleteOrder(int orderid) {
        orderRepo.deleteById(orderid);
    }

    public Ordersss createOrder(Ordersss ordersss) {
        UserClient.CartResponse cart=userClient.getCartById(ordersss.getCartid());
        ordersss.setCartDetail(cart);
        return orderRepo.save(ordersss);
    }

    private void DetailedCart(Ordersss ordersss){
        UserClient.CartResponse cart= userClient.getCartById(ordersss.getCartid());
        ordersss.setCartDetail(cart);
    }
}
