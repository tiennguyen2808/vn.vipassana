package com.vn.vipassana.domain.customer.repository;

import com.vn.vipassana.common.entity.HuongDan;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface HuongDanRepository extends JpaRepository<HuongDan, String> {
}
