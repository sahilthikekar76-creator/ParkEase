package com.parkease.backend.payment.webhook.repository;

import com.parkease.backend.payment.webhook.entity.MerchantWebhookEvent;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

public interface MerchantWebhookEventRepository
        extends JpaRepository<MerchantWebhookEvent, Long> {

    @Modifying
    @Query(value = """
            INSERT INTO merchant_webhook_events
                (event_id, event_type, received_at)
            VALUES
                (:eventId, :eventType, NOW())
            ON CONFLICT (event_id) DO NOTHING
            """, nativeQuery = true)
    int insertIfNotExists(
            @Param("eventId") String eventId,
            @Param("eventType") String eventType
    );
}