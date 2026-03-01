package com.vn.vipassana.domain.customer.repository;

import com.vn.vipassana.common.entity.NguyenLieu;
import com.vn.vipassana.domain.customer.repository.projection.TonKhoNguyenLieuProjection;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

@Repository
public interface TonKhoNguyenLieuRepository extends JpaRepository<NguyenLieu, String> {
    
    /**
     * Lấy tồn kho nguyên liệu theo khoá thiền với projection
     * FROM: ThucPhamNhapDauKhoa (nguyên liệu nhập đầu khoá)
     * JOIN: NguyenLieu - PhanLoai - DinhLuong - DonVi - NhaCungCapNguyenLieu - NhaCungCap
     */
    @Query(value = """
        SELECT 
            ROW_NUMBER() OVER (ORDER BY tpndk.ma) as stt,
            COALESCE(ncc.ten_nha_cung_cap, '') as tenNhaCungCap,
            COALESCE(pl.ten_phan_loai, '') as tenPhanLoai,
            nl.ten_nguyen_lieu as tenNguyenLieu,
            COALESCE(dv.ten_don_vi, '') as tenDonVi,
            CAST(tpndk.so_luong_nhap_30_nguoi AS DECIMAL(20,6)) as soLuongNhap30Nguoi,
            CAST(tpndk.so_luong_nhap_90_nguoi AS DECIMAL(20,6)) as soLuongNhap90Nguoi,
            CAST(tpndk.ton_cuoi_khoa AS DECIMAL(20,6)) as tonCuoiKhoa,
            CAST(tpndk.so_luong_nhap_dau_khoa AS DECIMAL(20,6)) as soLuongNhapDauKhoa,
            COALESCE(tpndk.ghi_chu, '') as ghiChu
        FROM thuc_pham_nhap_dau_khoa tpndk
        INNER JOIN nguyen_lieu nl ON tpndk.ma_nguyen_lieu = nl.ma
        LEFT JOIN phan_loai pl ON nl.ma_phan_loai = pl.ma
        LEFT JOIN nha_cung_cap_nguyen_lieu ncnl ON ncnl.ma_nguyen_lieu = nl.ma
        LEFT JOIN nha_cung_cap ncc ON ncnl.ma_nha_cung_cap = ncc.ma
        LEFT JOIN dinh_luong dl ON dl.ma_nguyen_lieu = nl.ma
        LEFT JOIN don_vi dv ON dl.ma_don_vi = dv.ma
        WHERE tpndk.ma_khoa_thien = :maKhoaThien
        ORDER BY tpndk.ma
        """,
        nativeQuery = true)
    Page<TonKhoNguyenLieuProjection> getTonKhoByKhoaThien(
            @Param("maKhoaThien") String maKhoaThien, 
            Pageable pageable);
}
