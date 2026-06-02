package com.example.baitur20091020.entity;

import com.example.baitur20091020.service.ServiceProvider;
import jakarta.persistence.*;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity
@Table(name = "provider_clients")
public class ProviderClient {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "service_provider_id", nullable = false)
    private ServiceProvider serviceProvider;

    @Column(nullable = false)
    private String requisite;

    @Column(name = "full_name", nullable = false)
    private String fullName;

    @Column(nullable = false, precision = 14, scale = 2)
    private BigDecimal balance;

    @Column(nullable = false)
    private Boolean active;

    @Column(name = "created_at", nullable = false)
    private LocalDateTime createdAt;

    public ProviderClient() {
    }

    public Long getId() {
        return id;
    }

    public ServiceProvider getServiceProvider() {
        return serviceProvider;
    }

    public String getRequisite() {
        return requisite;
    }

    public String getFullName() {
        return fullName;
    }

    public BigDecimal getBalance() {
        return balance;
    }

    public Boolean getActive() {
        return active;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public void setServiceProvider(ServiceProvider serviceProvider) {
        this.serviceProvider = serviceProvider;
    }

    public void setRequisite(String requisite) {
        this.requisite = requisite;
    }

    public void setFullName(String fullName) {
        this.fullName = fullName;
    }

    public void setBalance(BigDecimal balance) {
        this.balance = balance;
    }

    public void setActive(Boolean active) {
        this.active = active;
    }

    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }
}
