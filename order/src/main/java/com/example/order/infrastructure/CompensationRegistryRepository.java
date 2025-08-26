package com.example.order.infrastructure;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.order.domain.CompensationRegistry;

public interface CompensationRegistryRepository extends JpaRepository<CompensationRegistry, Long> {
}
