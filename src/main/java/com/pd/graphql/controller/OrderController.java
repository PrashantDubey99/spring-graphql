package com.pd.graphql.controller;

import com.pd.graphql.entity.Order;
import com.pd.graphql.entity.User;
import com.pd.graphql.service.OrderService;
import com.pd.graphql.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.graphql.data.method.annotation.Argument;
import org.springframework.graphql.data.method.annotation.MutationMapping;
import org.springframework.graphql.data.method.annotation.QueryMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
public class OrderController {
    @Autowired
    OrderService orderService;

    @Autowired
    UserService userService;

    @MutationMapping
    public Order createOrder(@Argument String orderDetail, @Argument String address, @Argument int price, @Argument Long userId) {
        Order order = new Order();
        order.setOrderDetail(orderDetail);
        order.setAddress(address);
        order.setPrice(price);
        User user = userService.findUserById(userId);
        order.setUser(user);
        return orderService.createOrder(order);
    }
    @QueryMapping
    public List<Order> getOrders(){
        return orderService.getOrders();
    }
    @QueryMapping
    public Order getOrderById(@Argument Long orderId){
        return orderService.getOrderById(orderId);
    }
    @MutationMapping
    public boolean deleteOrder(@Argument Long orderId){
        return orderService.deleteOrder(orderId);
    }
}
