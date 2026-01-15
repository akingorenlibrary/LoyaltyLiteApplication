package com.example.LoyaltyLiteApplication.domain;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "transactions")
public class Transaction {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(optional = false)
    @JoinColumn(name = "customer_id")
    private Customer customer;

    @ManyToOne(optional = false)
    @JoinColumn(name = "merchant_id")
    private Merchant merchant;

    @Column(nullable = true)
    private Integer amount;

    @Column(nullable = false)
    private Integer pointsDelta;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private TransactionType type;

    @Column(nullable = false)
    private LocalDateTime createdAt;

    @PrePersist
    void onCreate() {
        createdAt = LocalDateTime.now();
    }

    public Long getId() { return id; }
    public Customer getCustomer() { return customer; }
    public Merchant getMerchant() { return merchant; }
    public Integer getAmount() { return amount; }
    public Integer getPointsDelta() { return pointsDelta; }
    public TransactionType getType() { return type; }
    public LocalDateTime getCreatedAt() { return createdAt; }

    public void setCustomer(Customer customer) { this.customer = customer; }
    public void setMerchant(Merchant merchant) { this.merchant = merchant; }
    public void setAmount(Integer amount) { this.amount = amount; }
    public void setPointsDelta(Integer pointsDelta) { this.pointsDelta = pointsDelta; }
    public void setType(TransactionType type) { this.type = type; }
}
