package com.vn.vipassana.domain.customer.repository;

import com.vn.vipassana.common.entity.DonVi;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface DonViRepository extends JpaRepository<DonVi, String> {
}
