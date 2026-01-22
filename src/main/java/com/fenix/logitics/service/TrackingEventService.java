package com.fenix.logitics.service;


import java.time.LocalDateTime;
import java.util.Optional;
import java.util.UUID;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.fenix.logitics.entity.Tenant;
import com.fenix.logitics.entity.Tracking;
import com.fenix.logitics.entity.TrackingEvent;
import com.fenix.logitics.repository.TrackingEventRepository;
import com.fenix.logitics.repository.TrackingRepository;

@Service
public class TrackingEventService {

    private final TrackingEventRepository trackingEventRepository;
    private final TrackingRepository trackingRepository;

    public TrackingEventService(TrackingEventRepository trackingEventRepository, TrackingRepository trackingRepository) {
        this.trackingEventRepository = trackingEventRepository;
        this.trackingRepository = trackingRepository;
    }

    @Transactional
    public TrackingEvent upsertTrackingEvent(
            Tenant tenant,
            Tracking tracking,
            LocalDateTime eventTime,
            String eventCode,
            String eventDescription,
            String eventCity,
            String eventState,
            String eventCountry,
            String eventZip,
            String source,
            String eventHash
    ) {
        Optional<TrackingEvent> optional = trackingEventRepository
                .findByTenantAndEventHash(tenant, eventHash);

        if (optional.isPresent()) {
            // Idempotent, do nothing
            return optional.get();
        }

        TrackingEvent event = new TrackingEvent();
        event.setTrackingEventId(UUID.randomUUID());
        event.setTenant(tenant);
        event.setTracking(tracking);
        event.setEventTime(eventTime);
        event.setEventCode(eventCode);
        event.setEventDescription(eventDescription);
        event.setEventCity(eventCity);
        event.setEventState(eventState);
        event.setEventCountry(eventCountry);
        event.setEventZip(eventZip);
        event.setSource(source);
        event.setEventHash(eventHash);

        trackingEventRepository.save(event);

        // Update tracking rollup
        LocalDateTime lastEventAt = tracking.getLastEventAt();
        if (lastEventAt == null || lastEventAt.isBefore(eventTime)) {
            tracking.setLastEventAt(eventTime);
            tracking.setTrackingStatus(eventCode); // Assuming eventCode maps to tracking_status
            trackingRepository.save(tracking);
        }

        return event;
    }
}
