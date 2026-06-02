package com.example.baitur20091020.repository;

import com.example.baitur20091020.entity.AppUser;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface AppUserRepository extends JpaRepository<AppUser, Long> {

    Optional<AppUser> findByUsername(String username);

    Optional<AppUser> findByAccountNumber(String accountNumber);

    boolean existsByUsername(String username);

    boolean existsByAccountNumber(String accountNumber);
}