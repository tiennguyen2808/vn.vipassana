package com.vn.vipassana.domain.customer.repository;

import com.vn.vipassana.common.entity.ThucDon;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ThucDonRepository extends JpaRepository<ThucDon, String> {
}
