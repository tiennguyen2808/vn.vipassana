package com.vn.vipassana.domain.customer.repository;

import com.vn.vipassana.common.entity.Tinh;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface TinhRepository extends JpaRepository<Tinh, String> {
}
