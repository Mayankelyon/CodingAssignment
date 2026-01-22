package com.fenix.logitics.controller;


import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.logistics.service.TrackingService;
import com.fenix.logitics.dto.TrackingDTO;

@RestController
@RequestMapping("/api/tracking")
public class TrackingController {

    private final TrackingService trackingService;

    public TrackingController(TrackingService trackingService) {
        this.trackingService = trackingService;
    }

    @PostMapping
    public ResponseEntity<TrackingDTO> createTracking(@RequestBody TrackingDTO dto) {
        return ResponseEntity.ok(trackingService.createTracking(dto));
    }

    @GetMapping("/{trackingId}")
    public ResponseEntity<TrackingDTO> getTracking(@PathVariable String trackingId) {
        return ResponseEntity.ok(trackingService.getTracking(trackingId));
    }

    @GetMapping("/fulfillment/{fulfillmentId}")
    public ResponseEntity<List<TrackingDTO>> getByFulfillment(@PathVariable String fulfillmentId) {
        return ResponseEntity.ok(trackingService.getTrackingByFulfillment(fulfillmentId));
    }
}
