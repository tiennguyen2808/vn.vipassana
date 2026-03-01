package com.vn.vipassana.domain.customer.repository;

import com.vn.vipassana.common.entity.NhomNguyenLieu;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface NhomNguyenLieuRepository extends JpaRepository<NhomNguyenLieu, String> {
}
