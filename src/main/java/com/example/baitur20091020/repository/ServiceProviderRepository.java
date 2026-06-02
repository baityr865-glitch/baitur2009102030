package com.example.baitur20091020.repository;

import com.example.baitur20091020.entity.ServiceProvider;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ServiceProviderRepository extends JpaRepository<ServiceProvider, Long> {

    List<ServiceProvider> findAllByActiveTrueOrderByNameAsc();
}