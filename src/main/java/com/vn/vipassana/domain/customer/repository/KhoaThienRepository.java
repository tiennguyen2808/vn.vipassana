package com.vn.vipassana.domain.customer.repository;

import com.vn.vipassana.common.entity.KhoaThien;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface KhoaThienRepository extends JpaRepository<KhoaThien, String> {
}
