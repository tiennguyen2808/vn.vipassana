package com.vn.vipassana.domain.customer.repository;

import com.vn.vipassana.common.entity.QuyenHan;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface QuyenHanRepository extends JpaRepository<QuyenHan, String> {
    Optional<QuyenHan> findByMaQuyenHan(String maQuyenHan);
}
