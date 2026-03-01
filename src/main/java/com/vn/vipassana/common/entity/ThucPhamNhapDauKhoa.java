package com.vn.vipassana.common.entity;

import lombok.EqualsAndHashCode;
import lombok.Data;
import lombok.NoArgsConstructor;
import jakarta.persistence.*;

import java.math.BigDecimal;
import java.util.Date;

@EqualsAndHashCode(callSuper = false)
@Entity
@Table(name = "ThucPham_NhapDauKhoa")
@NoArgsConstructor
@Data
public class ThucPhamNhapDauKhoa extends BaseEntity {
    private static final long serialVersionUID = 1L;
    @Column(name = "so_luong", nullable = false)
    private BigDecimal soLuong;
    
    @Temporal(TemporalType.TIMESTAMP)
    @Column(name = "ngay_nhap")
    private Date ngayNhap;
    
    @Column(name = "so_luong_nhap_30_nguoi")
    private BigDecimal soLuongNhap30Nguoi;
    
    @Column(name = "so_luong_nhap_90_nguoi")
    private BigDecimal soLuongNhap90Nguoi;
    
    @Column(name = "ton_cuoi_khoa")
    private BigDecimal tonCuoiKhoa;
    
    @Column(name = "so_luong_nhap_dau_khoa")
    private BigDecimal soLuongNhapDauKhoa;
    
    @Column(name = "ghi_chu")
    @Lob
    private String ghiChu;
    
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "ma_nguyen_lieu")
    private NguyenLieu nguyenLieu;
    
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "ma_khoa_thien")
    private KhoaThien khoaThien;
}
