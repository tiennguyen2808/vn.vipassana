package com.vn.vipassana.domain.customer.repository;

import com.vn.vipassana.common.entity.ThucPhamNhapDauKhoa;
import com.vn.vipassana.common.entity.KhoaThien;
import com.vn.vipassana.common.entity.NguyenLieu;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;
import java.util.Optional;

@Repository
public interface ThucPhamNhapDauKhoaRepository extends JpaRepository<ThucPhamNhapDauKhoa, String> {
    List<ThucPhamNhapDauKhoa> findByKhoaThienAndNguyenLieu(KhoaThien khoaThien, NguyenLieu nguyenLieu);
    
    /**
     * Tìm tồn kho theo maKhoaThien và maNguyenLieu
     */
    Optional<ThucPhamNhapDauKhoa> findByKhoaThien_MaAndNguyenLieu_Ma(String maKhoaThien, String maNguyenLieu);
}
