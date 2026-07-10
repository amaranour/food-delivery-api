package com.nour.fooddelivery.service;
import com.nour.fooddelivery.model.Order;
import com.nour.fooddelivery.repository.OrderRepository;
import com.nour.fooddelivery.model.OrderStatus;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import java.time.LocalDateTime;
import java.util.List;

// marks this class as service component - spring will manage it
@Service
// Lombok: automatically generates a constructor for all final fields
@RequiredArgsConstructor
public class OrderService {

    //Spring automatically injects the repository here (dependency injection)
    // final means it cant be changes after initialization
    private final OrderRepository orderRepository;

    // create a new order and saves it to database
    public Order placeOrder(Order order) {
        // set order status to placed
        order.setStatus(OrderStatus.PLACED);
        // set the order time of creation
        order.setCreatedAt(LocalDateTime.now());
        // save the order into database
        return orderRepository.save(order);
    }
    // update the status of order given to status given
    public Order updateStatus(Long orderId, OrderStatus status) {
        // find order by its id
        Order order = orderRepository.findById(orderId).orElseThrow(() -> new RuntimeException("Order not found"));
        // set its status to the given param
        order.setStatus(status);
        // set time of update
        order.setUpdatedAt(LocalDateTime.now());
        return orderRepository.save(order);
    }

    // get orders by customer
    public List<Order> getOrdersByCustomer(String customerName){
        return orderRepository.findByCustomerName(customerName);
    }

    // get all orders
    public List<Order> getAllOrders(){
        return orderRepository.findAll();
    }
}
