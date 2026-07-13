package com.worldcup.tickets.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.time.LocalDateTime;

/**
 * JPA Entity — disimpan ke tabel `orders` di MySQL.
 * Class Order yang lama tetap dipakai sebagai form/DTO di layer web.
 */
@Entity
@Table(name = "orders")
public class OrderEntity {

    @Id
    @Column(name = "order_id", length = 20, nullable = false, unique = true)
    private String orderId;

    @NotBlank
    @Column(name = "full_name", nullable = false)
    private String fullName;

    @NotBlank
    @Email
    @Column(name = "email", nullable = false)
    private String email;

    @NotBlank
    @Column(name = "phone", nullable = false)
    private String phone;

    @NotBlank
    @Column(name = "id_number", nullable = false)
    private String idNumber;

    @NotNull
    @Column(name = "match_id", nullable = false)
    private Long matchId;

    @NotNull
    @Column(name = "category_id", nullable = false)
    private Long categoryId;

    @Min(1)
    @Column(name = "quantity", nullable = false)
    private int quantity;

    @Column(name = "total_price", nullable = false)
    private double totalPrice;

    @Column(name = "match_title")
    private String matchTitle;

    @Column(name = "category_name")
    private String categoryName;

    @Column(name = "status", length = 20)
    private String status;

    @Column(name = "created_at", nullable = false, updatable = false)
    private LocalDateTime createdAt;

    @Column(name = "updated_at", nullable = false)
    private LocalDateTime updatedAt;

    @PrePersist
    protected void onCreate() {
        this.createdAt = LocalDateTime.now();
        this.updatedAt = LocalDateTime.now();
    }

    @PreUpdate
    protected void onUpdate() {
        this.updatedAt = LocalDateTime.now();
    }

    public OrderEntity() {}

    // ── getters & setters ─────────────────────────────────────

    public String getOrderId() { return orderId; }
    public void setOrderId(String orderId) { this.orderId = orderId; }

    public String getFullName() { return fullName; }
    public void setFullName(String fullName) { this.fullName = fullName; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    public String getPhone() { return phone; }
    public void setPhone(String phone) { this.phone = phone; }

    public String getIdNumber() { return idNumber; }
    public void setIdNumber(String idNumber) { this.idNumber = idNumber; }

    public Long getMatchId() { return matchId; }
    public void setMatchId(Long matchId) { this.matchId = matchId; }

    public Long getCategoryId() { return categoryId; }
    public void setCategoryId(Long categoryId) { this.categoryId = categoryId; }

    public int getQuantity() { return quantity; }
    public void setQuantity(int quantity) { this.quantity = quantity; }

    public double getTotalPrice() { return totalPrice; }
    public void setTotalPrice(double totalPrice) { this.totalPrice = totalPrice; }

    public String getMatchTitle() { return matchTitle; }
    public void setMatchTitle(String matchTitle) { this.matchTitle = matchTitle; }

    public String getCategoryName() { return categoryName; }
    public void setCategoryName(String categoryName) { this.categoryName = categoryName; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }

    public LocalDateTime getCreatedAt() { return createdAt; }
    public void setCreatedAt(LocalDateTime createdAt) { this.createdAt = createdAt; }

    public LocalDateTime getUpdatedAt() { return updatedAt; }
    public void setUpdatedAt(LocalDateTime updatedAt) { this.updatedAt = updatedAt; }

    // ── helper: konversi dari DTO Order ke Entity ─────────────

    public static OrderEntity fromOrder(Order order) {
        OrderEntity e = new OrderEntity();
        e.setOrderId(order.getOrderId());
        e.setFullName(order.getFullName());
        e.setEmail(order.getEmail());
        e.setPhone(order.getPhone());
        e.setIdNumber(order.getIdNumber());
        e.setMatchId(order.getMatchId());
        e.setCategoryId(order.getCategoryId());
        e.setQuantity(order.getQuantity());
        e.setTotalPrice(order.getTotalPrice());
        e.setMatchTitle(order.getMatchTitle());
        e.setCategoryName(order.getCategoryName());
        e.setStatus(order.getStatus());
        return e;
    }

    // ── helper: konversi dari Entity ke DTO Order ─────────────

    public Order toOrder() {
        Order o = new Order();
        o.setOrderId(this.orderId);
        o.setFullName(this.fullName);
        o.setEmail(this.email);
        o.setPhone(this.phone);
        o.setIdNumber(this.idNumber);
        o.setMatchId(this.matchId);
        o.setCategoryId(this.categoryId);
        o.setQuantity(this.quantity);
        o.setTotalPrice(this.totalPrice);
        o.setMatchTitle(this.matchTitle);
        o.setCategoryName(this.categoryName);
        o.setStatus(this.status);
        return o;
    }
}
