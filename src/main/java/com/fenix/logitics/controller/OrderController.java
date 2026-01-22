package com.fenix.logitics.controller;


import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.logistics.service.OrderService;
import com.fenix.logitics.dto.OrderDTO;

@RestController
@RequestMapping("/api/orders")
public class OrderController {

    private final OrderService orderService;

    public OrderController(OrderService orderService) {
        this.orderService = orderService;
    }

    @PostMapping
    public ResponseEntity<OrderDTO> createOrUpdateOrder(@RequestBody OrderDTO orderDTO) {
        OrderDTO result = orderService.createOrUpdateOrder(orderDTO);
        return ResponseEntity.ok(result);
    }

    @GetMapping("/{orderId}")
    public ResponseEntity<OrderDTO> getOrder(@PathVariable String orderId) {
        return ResponseEntity.ok(orderService.getOrder(orderId));
    }

    @GetMapping("/tenant/{tenantId}/store/{storeId}")
    public ResponseEntity<List<OrderDTO>> getOrdersByStore(
            @PathVariable String tenantId,
            @PathVariable String storeId
    ) {
        List<OrderDTO> orders = orderService.getOrdersByStore(tenantId, storeId);
        return ResponseEntity.ok(orders);
    }
}
