package com.vn.vipassana.domain.customer.repository;

import com.vn.vipassana.common.entity.DinhLuong;
import com.vn.vipassana.common.entity.NguyenLieu;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface DinhLuongRepository extends JpaRepository<DinhLuong, String> {
    List<DinhLuong> findByNguyenLieu(NguyenLieu nguyenLieu);
}
