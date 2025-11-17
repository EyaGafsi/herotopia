package org.example.herotopia.service.ServiceImpl;

import org.example.herotopia.entity.Order;
import org.example.herotopia.entity.OrderStatus;
import org.example.herotopia.entity.User;
import org.example.herotopia.repository.OrderRepository;
import org.example.herotopia.repository.UserRepository;
import org.example.herotopia.service.OrderService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Date;
import java.util.List;

@Service

public class OrderServiceImpl implements OrderService {
    @Autowired
    private OrderRepository orderRepository;
    @Autowired
    private UserRepository userRepository;

    public Order createOrder(Long buyerId, Order order) {
        User buyer = userRepository.findById(buyerId)
                .orElseThrow(() -> new RuntimeException("Buyer not found"));

        order.setBuyer(buyer);
        order.setOrderDate(new Date());

        if (order.getStatus() == null) {
            order.setStatus(OrderStatus.PENDING);
        }

        return orderRepository.save(order);
    }

    public List<Order> getAllOrders() {
        return orderRepository.findAll();
    }

    public Order getOrderById(Long id) {
        return orderRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Order not found"));
    }

    public Order updateOrder(Long id, Order updatedOrder) {
        Order existing = getOrderById(id);

        existing.setTotalAmount(updatedOrder.getTotalAmount());
        existing.setStatus(updatedOrder.getStatus());

        return orderRepository.save(existing);
    }

    public void deleteOrder(Long id) {
        orderRepository.deleteById(id);
    }

    public List<Order> getOrdersByBuyer(Long buyerId) {
        return orderRepository.findByBuyer_UserId(buyerId);
    }
}

