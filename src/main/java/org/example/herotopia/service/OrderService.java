package org.example.herotopia.service;

import org.example.herotopia.entity.Order;
import org.example.herotopia.entity.OrderStatus;
import org.example.herotopia.entity.User;

import java.util.Date;
import java.util.List;

public interface OrderService {

     Order createOrder(Long buyerId, Order order) ;
     List<Order> getAllOrders() ;

     Order getOrderById(Long id);

     Order updateOrder(Long id, Order updatedOrder);
     void deleteOrder(Long id) ;

     List<Order> getOrdersByBuyer(Long buyerId);}