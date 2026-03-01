package com.vn.vipassana.common.entity;

import lombok.EqualsAndHashCode;
import lombok.Data;
import lombok.NoArgsConstructor;
import jakarta.persistence.*;

@EqualsAndHashCode(callSuper = false)
@Entity
@Table(name = "DiaChi")
@NoArgsConstructor
@Data
public class DiaChi extends BaseEntity {
    private static final long serialVersionUID = 1L;
    @Column(name = "ten_dia_chi", nullable = false)
    private String tenDiaChi;
    
    @Column(name = "chi_tiet")
    private String chiTiet;
    
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "ma_phuong_xa")
    private PhuongXa phuongXa;
}
