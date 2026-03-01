package com.vn.vipassana.domain.customer.repository;

import com.vn.vipassana.common.entity.NhomNguoi;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface NhomNguoiRepository extends JpaRepository<NhomNguoi, String> {
}
