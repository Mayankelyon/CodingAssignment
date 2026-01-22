package com.fenix.logitics.repository;


import java.util.Optional;
import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.fenix.logitics.entity.Tenant;
import com.fenix.logitics.entity.TrackingEvent;

@Repository
public interface TrackingEventRepository extends JpaRepository<TrackingEvent, UUID> {

    Optional<TrackingEvent> findByTenantAndEventHash(Tenant tenant, String eventHash);
}
