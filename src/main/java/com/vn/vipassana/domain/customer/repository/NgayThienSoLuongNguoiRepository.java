package com.vn.vipassana.domain.customer.repository;

import com.vn.vipassana.common.entity.NgayThienSoLuongNguoi;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

/**
 * Repository cho NgayThienSoLuongNguoi
 */
@Repository
public interface NgayThienSoLuongNguoiRepository extends JpaRepository<NgayThienSoLuongNguoi, String> {
}
