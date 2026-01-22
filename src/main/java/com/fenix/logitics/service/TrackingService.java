package com.fenix.logitics.service;


import java.time.LocalDateTime;
import java.util.Optional;
import java.util.UUID;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.fenix.logitics.entity.Fulfillment;
import com.fenix.logitics.entity.Tenant;
import com.fenix.logitics.entity.Tracking;
import com.fenix.logitics.repository.TrackingRepository;

@Service
public class TrackingService {

    private final TrackingRepository trackingRepository;

    public TrackingService(TrackingRepository trackingRepository) {
        this.trackingRepository = trackingRepository;
    }

    @Transactional
    public Tracking upsertTracking(
            Tenant tenant,
            Fulfillment fulfillment,
            String trackingNumber,
            String trackingUrl,
            String carrier,
            String trackingStatus,
            boolean isPrimary,
            LocalDateTime lastEventAt
    ) {
        Optional<Tracking> optional = trackingRepository
                .findByTenantAndTrackingNumber(tenant, trackingNumber);

        if (optional.isPresent()) {
            Tracking existing = optional.get();
            existing.setCarrier(carrier);
            existing.setTrackingUrl(trackingUrl);
            existing.setTrackingStatus(trackingStatus);
            existing.setPrimary(isPrimary);
            if (lastEventAt != null && (existing.getLastEventAt() == null || existing.getLastEventAt().isBefore(lastEventAt))) {
                existing.setLastEventAt(lastEventAt);
            }
            return trackingRepository.save(existing);
        }

        Tracking tracking = new Tracking();
        tracking.setTrackingId(UUID.randomUUID());
        tracking.setTenant(tenant);
        tracking.setFulfillment(fulfillment);
        tracking.setTrackingNumber(trackingNumber);
        tracking.setTrackingUrl(trackingUrl);
        tracking.setCarrier(carrier);
        tracking.setTrackingStatus(trackingStatus);
        tracking.setPrimary(isPrimary);
        tracking.setLastEventAt(lastEventAt);

        return trackingRepository.save(tracking);
    }
}
