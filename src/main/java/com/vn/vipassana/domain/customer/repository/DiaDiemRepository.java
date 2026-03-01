package com.vn.vipassana.domain.customer.repository;

import com.vn.vipassana.common.entity.DiaDiem;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface DiaDiemRepository extends JpaRepository<DiaDiem, String> {
}
