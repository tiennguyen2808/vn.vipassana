package com.vn.vipassana.domain.customer.repository;

import com.vn.vipassana.common.entity.NguyenLieu;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface NguyenLieuRepository extends JpaRepository<NguyenLieu, String> {
}
