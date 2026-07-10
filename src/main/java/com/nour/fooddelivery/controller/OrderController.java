package com.nour.fooddelivery.controller;
import com.nour.fooddelivery.model.*;
import com.nour.fooddelivery.service.OrderService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

// Marks the class as Rest controller - handles HTTP requests
@RestController
// Base URL for all endpoints in this controller
@RequestMapping("/api/orders")
// generates constructor for final fields
@RequiredArgsConstructor
public class OrderController {

    // spring injects the service automatically
    private final OrderService orderService;

    // POST /api/orders/ - place a new order
    @PostMapping
    public ResponseEntity<Order> placeOrder(@RequestBody Order order) {
        //Pass the order to service and return it with 200 ok
        return ResponseEntity.ok(orderService.placeOrder(order));
    }

    // PUT /api/orders/1/status?status=PREPARING  - update order status

    @PutMapping("/{id}/status")
    public ResponseEntity<Order> updateStatus(
        @PathVariable Long id,
        @RequestParam String status) {
        OrderStatus orderStatus = OrderStatus.valueOf(status.toUpperCase());
        return ResponseEntity.ok(orderService.updateStatus(id, orderStatus));
    }

    // Get /api/orders/customer/John  - get all orders for a customer
    @GetMapping("/customer/{customerName}")
    public ResponseEntity<List<Order>> getOrder(@PathVariable String customerName) {
        return ResponseEntity.ok(orderService.getOrdersByCustomer(customerName));
    }

    @GetMapping
    public ResponseEntity<List<Order>> getAllOrder(){
        return ResponseEntity.ok(orderService.getAllOrders());
    }
}
