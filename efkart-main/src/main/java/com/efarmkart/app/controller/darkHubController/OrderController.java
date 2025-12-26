package com.efarmkart.app.controller.darkHubController;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.efarmkart.app.exception.ResourceNotFoundException;
import com.efarmkart.app.model.darkHubModel.Order;
import com.efarmkart.app.response.ApiResponse;
import com.efarmkart.app.service.darkHubService.OrderService;

import lombok.Data;
import lombok.RequiredArgsConstructor;

@RestController
@Data
@RequiredArgsConstructor
@RequestMapping("/api/orders")
public class OrderController {

    @Autowired
    private OrderService orderService;

    @GetMapping("/all")
    public ResponseEntity<ApiResponse<List<Order>>> getAllOrders() {
        List<Order> response = orderService.getAll();
        if (response == null || response.isEmpty()) {
            throw new ResourceNotFoundException("No orders found");
        }
        return ResponseEntity.ok(new ApiResponse<>("Orders found", response, true));
    }

    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<Optional<Order>>> getOrderById(@PathVariable Long id) {
        Optional<Order> res = orderService.findBYId(id);
        if (res.isEmpty()) {
            throw new ResourceNotFoundException("Order not found for ID: " + id);
        }
        return ResponseEntity.ok(new ApiResponse<>("Order found", res, true));
    }

    @PostMapping
    public ResponseEntity<ApiResponse<Order>> createOrder(@RequestBody Order order) {
        Order res = orderService.createOrder(order);
        return ResponseEntity.ok(new ApiResponse<>("Order created", res, true));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponse<String>> deleteOrder(@PathVariable Long id) {
        String result = orderService.deleteOrder(id);
        if (result == null) {
            throw new ResourceNotFoundException("Order not found for deletion");
        }
        return ResponseEntity.ok(new ApiResponse<>("Order deleted", result, true));
    }
}