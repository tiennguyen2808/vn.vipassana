package com.vn.vipassana.common.entity;

import lombok.EqualsAndHashCode;
import lombok.Data;
import lombok.NoArgsConstructor;
import jakarta.persistence.*;

import java.math.BigDecimal;

@EqualsAndHashCode(callSuper = false)
@Entity
@Table(name = "DinhLuong")
@NoArgsConstructor
@Data
public class DinhLuong extends BaseEntity {
    private static final long serialVersionUID = 1L;
    @Column(name = "so_luong", nullable = false)
    private BigDecimal soLuong;
    
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "ma_don_vi")
    private DonVi donVi;
    
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "ma_nhom_nguoi")
    private NhomNguoi nhomNguoi;
    
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "ma_nguyen_lieu")
    private NguyenLieu nguyenLieu;
}
