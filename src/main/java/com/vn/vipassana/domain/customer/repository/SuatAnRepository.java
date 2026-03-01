package com.vn.vipassana.domain.customer.repository;

import com.vn.vipassana.common.entity.SuatAn;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

/**
 * Repository cho Suất ăn
 */
@Repository
public interface SuatAnRepository extends JpaRepository<SuatAn, String> {
}
