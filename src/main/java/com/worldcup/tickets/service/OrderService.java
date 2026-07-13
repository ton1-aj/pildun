package com.worldcup.tickets.service;

import com.worldcup.tickets.model.Match;
import com.worldcup.tickets.model.Order;
import com.worldcup.tickets.model.OrderEntity;
import com.worldcup.tickets.model.TicketCategory;
import com.worldcup.tickets.repository.OrderRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Service
public class OrderService {

    private final OrderRepository orderRepository;
    private final MatchService matchService;

    public OrderService(OrderRepository orderRepository, MatchService matchService) {
        this.orderRepository = orderRepository;
        this.matchService = matchService;
    }

    /**
     * Siapkan object Order (DTO) untuk ditampilkan di form checkout,
     * belum disimpan ke database.
     */
    public Order prepareOrder(Long matchId, Long categoryId) {
        Order order = new Order();
        order.setMatchId(matchId);
        order.setCategoryId(categoryId);

        matchService.getMatchById(matchId).ifPresent(match -> {
            order.setMatchTitle(match.getMatchTitle());
            match.getTicketCategories().stream()
                    .filter(c -> c.getId().equals(categoryId))
                    .findFirst()
                    .ifPresent(cat -> {
                        order.setCategoryName(cat.getName());
                        order.setTotalPrice(cat.getPrice());
                    });
        });

        return order;
    }

    /**
     * Proses order: hitung total, generate ID, lalu simpan ke MySQL.
     */
    @Transactional
    public Order processOrder(Order order) {
        // Hitung ulang harga berdasarkan quantity
        Optional<TicketCategory> category = matchService.getCategoryById(
                order.getMatchId(), order.getCategoryId());
        Optional<Match> match = matchService.getMatchById(order.getMatchId());

        category.ifPresent(cat -> {
            order.setTotalPrice(cat.getPrice() * order.getQuantity());
            order.setCategoryName(cat.getName());
        });

        match.ifPresent(m -> order.setMatchTitle(m.getMatchTitle()));

        // Generate kode pesanan unik
        order.setOrderId("WC2026-" + UUID.randomUUID().toString().substring(0, 8).toUpperCase());
        order.setStatus("CONFIRMED");

        // Simpan ke MySQL lewat JPA
        OrderEntity entity = OrderEntity.fromOrder(order);
        orderRepository.save(entity);

        return order;
    }

    /**
     * Ambil order dari MySQL berdasarkan orderId.
     */
    @Transactional(readOnly = true)
    public Optional<Order> getOrderById(String orderId) {
        return orderRepository.findByOrderId(orderId)
                .map(OrderEntity::toOrder);
    }

    /**
     * Ambil semua order dari MySQL, diurutkan terbaru dulu.
     */
    @Transactional(readOnly = true)
    public List<Order> getAllOrders() {
        return orderRepository.findAllByOrderByCreatedAtDesc()
                .stream()
                .map(OrderEntity::toOrder)
                .toList();
    }
}
