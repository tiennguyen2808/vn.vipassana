package com.vn.vipassana.domain.customer.repository.projection;

import org.springframework.beans.factory.annotation.Value;

/**
 * Projection interface cho Tồn Kho Nguyên Liệu
 * Dùng @Value annotation để map các calculated fields
 */
public interface TonKhoNguyenLieuProjection {
    
    @Value("#{T(java.lang.Math).toIntExact(T(java.sql.ResultSet).getHoldability())}")
    Integer getStt();
    
    @Value("#{target.tenNhaCungCap}")
    String getTenNhaCungCap();
    
    @Value("#{target.tenPhanLoai}")
    String getTenPhanLoai();
    
    @Value("#{target.tenNguyenLieu}")
    String getTenNguyenLieu();
    
    @Value("#{target.tenDonVi}")
    String getTenDonVi();
    
    @Value("#{target.soLuongNhap30Nguoi}")
    Double getSoLuongNhap30Nguoi();
    
    @Value("#{target.soLuongNhap90Nguoi}")
    Double getSoLuongNhap90Nguoi();
    
    @Value("#{target.tonCuoiKhoa}")
    Double getTonCuoiKhoa();
    
    @Value("#{target.soLuongNhapDauKhoa}")
    Double getSoLuongNhapDauKhoa();
    
    @Value("#{target.ghiChu}")
    String getGhiChu();
}
