package com.fenix.logitics.controller;

package com.example.logistics.controller;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.logistics.service.TrackingEventService;
import com.fenix.logitics.dto.TrackingEventDTO;

@RestController
@RequestMapping("/api/tracking-events")
public class TrackingEventController {

    private final TrackingEventService trackingEventService;

    public TrackingEventController(TrackingEventService trackingEventService) {
        this.trackingEventService = trackingEventService;
    }

    @PostMapping
    public ResponseEntity<TrackingEventDTO> createEvent(@RequestBody TrackingEventDTO dto) {
        return ResponseEntity.ok(trackingEventService.createEvent(dto));
    }

    @GetMapping("/{eventId}")
    public ResponseEntity<TrackingEventDTO> getEvent(@PathVariable String eventId) {
        return ResponseEntity.ok(trackingEventService.getEvent(eventId));
    }

    @GetMapping("/tracking/{trackingId}")
    public ResponseEntity<List<TrackingEventDTO>> getByTracking(@PathVariable String trackingId) {
        return ResponseEntity.ok(trackingEventService.getEventsByTracking(trackingId));
    }
}
