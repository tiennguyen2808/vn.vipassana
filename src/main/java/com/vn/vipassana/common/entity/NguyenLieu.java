package com.vn.vipassana.common.entity;

import lombok.EqualsAndHashCode;
import lombok.Data;
import lombok.NoArgsConstructor;
import jakarta.persistence.*;

@EqualsAndHashCode(callSuper = false)
@Entity
@Table(name = "NguyenLieu")
@NoArgsConstructor
@Data
public class NguyenLieu extends BaseEntity {
    private static final long serialVersionUID = 1L;
    @Column(name = "ten_nguyen_lieu", nullable = false)
    private String tenNguyenLieu;
    
    @Column(name = "mo_ta")
    private String moTa;
    
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "ma_phan_loai")
    private PhanLoai phanLoai;
    
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "ma_nhom_nguyen_lieu")
    private NhomNguyenLieu nhomNguyenLieu;
}
