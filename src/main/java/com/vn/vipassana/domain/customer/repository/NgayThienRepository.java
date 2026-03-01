package com.vn.vipassana.domain.customer.repository;

import com.vn.vipassana.common.entity.NgayThien;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface NgayThienRepository extends JpaRepository<NgayThien, String> {
}
