package com.vn.vipassana.domain.customer.repository;

import com.vn.vipassana.common.entity.DinhLuongThucTe;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface DinhLuongThucTeRepository extends JpaRepository<DinhLuongThucTe, String> {
}
