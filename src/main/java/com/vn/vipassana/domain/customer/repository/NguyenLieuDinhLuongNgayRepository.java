package com.vn.vipassana.domain.customer.repository;

import com.vn.vipassana.common.entity.NguyenLieuDinhLuongNgay;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface NguyenLieuDinhLuongNgayRepository extends JpaRepository<NguyenLieuDinhLuongNgay, String> {
}
