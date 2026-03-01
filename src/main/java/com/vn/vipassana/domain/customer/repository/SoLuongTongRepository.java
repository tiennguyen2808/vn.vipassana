package com.vn.vipassana.domain.customer.repository;

import com.vn.vipassana.common.entity.SoLuongTong;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface SoLuongTongRepository extends JpaRepository<SoLuongTong, String> {
}
