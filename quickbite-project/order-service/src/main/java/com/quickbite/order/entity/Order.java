package com.quickbite.order.entity;

import java.time.LocalDateTime;

import jakarta.persistence.*;

/** Table "orders" - created/updated by Hibernate (ddl-auto: update). */
@Entity
@Table(name = "orders")
public class Order {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "user_id", nullable = false)
    private Long userId;

    @Column(name = "restaurant_id", nullable = false)
    private Long restaurantId;

    @Column(name = "restaurant_name", nullable = false, length = 150)
    private String restaurantName;

    @Column(name = "menu_item", nullable = false, length = 150)
    private String menuItem;

    @Column(nullable = false)
    private long price;

    @Column(nullable = false, length = 20)
    private String status;

    @Column(length = 300)
    private String note;

    // DEFAULT keeps the existing JdbcTemplate INSERT (without created_at) working
    @Column(name = "created_at", nullable = false, columnDefinition = "TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP")
    private LocalDateTime createdAt;

    public Long getId() { return id; }
    public Long getUserId() { return userId; }
    public Long getRestaurantId() { return restaurantId; }
    public String getRestaurantName() { return restaurantName; }
    public String getMenuItem() { return menuItem; }
    public long getPrice() { return price; }
    public String getStatus() { return status; }
    public String getNote() { return note; }
    public LocalDateTime getCreatedAt() { return createdAt; }
}
