package com.vn.vipassana.domain.customer.repository;

import com.vn.vipassana.common.entity.SoLuongTSAnChieu;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface SoLuongTSAnChieuRepository extends JpaRepository<SoLuongTSAnChieu, String> {
}
