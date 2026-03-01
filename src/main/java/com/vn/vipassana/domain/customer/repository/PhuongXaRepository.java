package com.vn.vipassana.domain.customer.repository;

import com.vn.vipassana.common.entity.PhuongXa;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface PhuongXaRepository extends JpaRepository<PhuongXa, String> {
}
