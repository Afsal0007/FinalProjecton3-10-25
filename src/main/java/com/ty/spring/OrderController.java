
package com.ty.spring;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/orders")
public class OrderController {

    @Autowired
    private OrderRepository orderRepo;

    @Autowired
    private UserDao userRepo;

    @Autowired
    private ItemRepository itemRepo;

    // Get all orders
    @GetMapping
    public List<Order> getAllOrders() {
        return orderRepo.findAll();
    }

    // Place a new order
    @PostMapping
    public Order placeOrder(@RequestParam Long userId, @RequestParam List<Long> itemIds) {
        User user = userRepo.findById(userId)
                .orElseThrow(() -> new RuntimeException("User not found"));

        List<Item> items = itemRepo.findAllById(itemIds);

        Order order = new Order();
        order.setUser(user);
        order.setItems(items);
        order.setStatus("PLACED");

        return orderRepo.save(order);
    }

    // Update order status
    @PutMapping("/{orderId}/status")
    public Order updateStatus(@PathVariable Long orderId, @RequestParam String status) {
        Order order = orderRepo.findById(orderId)
                .orElseThrow(() -> new RuntimeException("Order not found"));

        order.setStatus(status);
        return orderRepo.save(order);
    }
}
