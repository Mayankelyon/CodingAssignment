package com.fenix.logitics.controller;


import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.logistics.service.FulfillmentService;
import com.fenix.logitics.dto.FulfillmentDTO;

@RestController
@RequestMapping("/api/fulfillments")
public class FulfillmentController {

    private final FulfillmentService fulfillmentService;

    public FulfillmentController(FulfillmentService fulfillmentService) {
        this.fulfillmentService = fulfillmentService;
    }

    @PostMapping
    public ResponseEntity<FulfillmentDTO> createFulfillment(@RequestBody FulfillmentDTO dto) {
        return ResponseEntity.ok(fulfillmentService.createFulfillment(dto));
    }

    @GetMapping("/{fulfillmentId}")
    public ResponseEntity<FulfillmentDTO> getFulfillment(@PathVariable String fulfillmentId) {
        return ResponseEntity.ok(fulfillmentService.getFulfillment(fulfillmentId));
    }

    @GetMapping("/order/{orderId}")
    public ResponseEntity<List<FulfillmentDTO>> getByOrder(@PathVariable String orderId) {
        return ResponseEntity.ok(fulfillmentService.getFulfillmentsByOrder(orderId));
    }
}
