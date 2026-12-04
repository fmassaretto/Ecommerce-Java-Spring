package com.fabio.orderservice.Repositories;

import com.fabio.orderservice.models.entities.OrderOutboxEventEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.UUID;

@Repository
public interface OrderOutboxEventRepository extends JpaRepository<OrderOutboxEventEntity, UUID> {
    List<OrderOutboxEventEntity> findTop100ByPublishedIsFalseOrderByCreatedAtAsc();
}
