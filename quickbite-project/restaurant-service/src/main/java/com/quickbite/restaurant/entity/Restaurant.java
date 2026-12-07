package com.quickbite.restaurant.entity;

import jakarta.persistence.*;

/** Table "restaurants" - created/updated by Hibernate (ddl-auto: update). */
@Entity
@Table(name = "restaurants")
public class Restaurant {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, unique = true, length = 150)
    private String name;

    @Column(name = "menu_item", nullable = false, length = 150)
    private String menuItem;

    @Column(nullable = false)
    private long price;

    @Column(name = "is_open", nullable = false, columnDefinition = "BOOLEAN NOT NULL DEFAULT TRUE")
    private boolean isOpen = true;

    public Long getId() { return id; }
    public String getName() { return name; }
    public String getMenuItem() { return menuItem; }
    public long getPrice() { return price; }
    public boolean isOpen() { return isOpen; }
}
