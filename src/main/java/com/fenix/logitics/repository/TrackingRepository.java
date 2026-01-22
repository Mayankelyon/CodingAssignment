package com.fenix.logitics.repository;


import java.util.Optional;
import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.fenix.logitics.entity.Tenant;
import com.fenix.logitics.entity.Tracking;

@Repository
public interface TrackingRepository extends JpaRepository<Tracking, UUID> {

    Optional<Tracking> findByTenantAndTrackingNumber(Tenant tenant, String trackingNumber);
}
