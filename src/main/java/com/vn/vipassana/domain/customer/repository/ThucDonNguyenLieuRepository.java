package com.vn.vipassana.domain.customer.repository;

import com.vn.vipassana.common.entity.ThucDonNguyenLieu;
import com.vn.vipassana.common.entity.NguyenLieu;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface ThucDonNguyenLieuRepository extends JpaRepository<ThucDonNguyenLieu, String> {
    List<ThucDonNguyenLieu> findByNguyenLieu(NguyenLieu nguyenLieu);
}
