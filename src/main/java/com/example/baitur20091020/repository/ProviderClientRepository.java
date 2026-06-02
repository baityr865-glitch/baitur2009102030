package com.example.baitur20091020.repository;

import com.example.baitur20091020.entity.ProviderClient;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface ProviderClientRepository extends JpaRepository<ProviderClient, Long> {

    Optional<ProviderClient> findByServiceProviderIdAndRequisiteAndActiveTrue(Long serviceProviderId, String requisite);

    boolean existsByServiceProviderIdAndRequisite(Long serviceProviderId, String requisite);
}