package com.vn.vipassana.domain.customer.repository;

import com.vn.vipassana.common.entity.NhaCungCapNguyenLieu;
import com.vn.vipassana.common.entity.NguyenLieu;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface NhaCungCapNguyenLieuRepository extends JpaRepository<NhaCungCapNguyenLieu, String> {
    List<NhaCungCapNguyenLieu> findByNguyenLieu(NguyenLieu nguyenLieu);
}
