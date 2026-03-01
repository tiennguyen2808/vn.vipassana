package com.vn.vipassana.domain.customer.repository;

import com.vn.vipassana.common.entity.NgayThienBuoiSuatAn;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

/**
 * Repository cho Ngày thiền - Buổi - Suất ăn
 */
@Repository
public interface NgayThienBuoiSuatAnRepository extends JpaRepository<NgayThienBuoiSuatAn, String> {
}
