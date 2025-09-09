package com.pd.graphql.service;

import com.pd.graphql.entity.Order;
import com.pd.graphql.helper.ExceptionHelper;
import com.pd.graphql.repository.OrderDao;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class OrderService {
    @Autowired
    OrderDao orderDao;

    public Order createOrder(Order order) {
        return orderDao.save(order);
    }
    public List<Order> getOrders() {
        return orderDao.findAll();
    }
    public Order getOrderById(Long orderId) {
        return orderDao.findById(orderId).orElseThrow(ExceptionHelper::throwRuntimeException);
    }
    public boolean deleteOrder(Long orderId) {
        Order order = orderDao.findById(orderId).orElseThrow(ExceptionHelper::throwRuntimeException);
        orderDao.delete(order);
        return true;
    }
}
