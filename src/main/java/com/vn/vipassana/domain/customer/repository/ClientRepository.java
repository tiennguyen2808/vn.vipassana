package com.vn.vipassana.domain.customer.repository;

import com.vn.vipassana.common.entity.Client;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface ClientRepository extends JpaRepository<Client, Long> {
    Optional<Client> findByUuid(String clientUuid);
}