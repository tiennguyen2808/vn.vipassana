package com.vn.vipassana.domain.customer.repository;

import com.vn.vipassana.common.entity.MonNguyenLieu;
import com.vn.vipassana.common.entity.NguyenLieu;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface MonNguyenLieuRepository extends JpaRepository<MonNguyenLieu, String> {
    List<MonNguyenLieu> findByNguyenLieu(NguyenLieu nguyenLieu);
}
