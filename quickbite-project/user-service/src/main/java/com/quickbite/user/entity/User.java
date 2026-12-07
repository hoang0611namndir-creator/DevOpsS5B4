package com.quickbite.user.entity;

import jakarta.persistence.*;

/** Table "users" - created/updated by Hibernate (ddl-auto: update). */
@Entity
@Table(name = "users")
public class User {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "full_name", nullable = false, length = 100)
    private String fullName;

    @Column(nullable = false, unique = true, length = 150)
    private String email;

    // Kept for the existing JdbcTemplate code (wallet deduct / refund)
    @Column(name = "wallet_balance", nullable = false, columnDefinition = "BIGINT NOT NULL DEFAULT 0")
    private long walletBalance;

    public Long getId() { return id; }
    public String getFullName() { return fullName; }
    public void setFullName(String fullName) { this.fullName = fullName; }
    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }
    public long getWalletBalance() { return walletBalance; }
    public void setWalletBalance(long walletBalance) { this.walletBalance = walletBalance; }
}
