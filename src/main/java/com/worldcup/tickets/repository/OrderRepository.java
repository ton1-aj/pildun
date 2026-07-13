package com.worldcup.tickets.repository;

import com.worldcup.tickets.model.OrderEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface OrderRepository extends JpaRepository<OrderEntity, String> {

    Optional<OrderEntity> findByOrderId(String orderId);

    List<OrderEntity> findAllByEmailOrderByCreatedAtDesc(String email);

    List<OrderEntity> findAllByOrderByCreatedAtDesc();
}
