package com.vn.vipassana.common.entity;

import lombok.EqualsAndHashCode;
import lombok.Data;
import lombok.NoArgsConstructor;
import jakarta.persistence.*;

import java.util.Date;

@EqualsAndHashCode(callSuper = false)
@Entity
@Table(name = "KhoaThien")
@NoArgsConstructor
@Data
public class KhoaThien extends BaseEntity {
    private static final long serialVersionUID = 1L;
    @Column(name = "ten_khoa_thien", nullable = false)
    private String tenKhoaThien;
    
    @Column(name = "mo_ta")
    private String moTa;
    
    @Temporal(TemporalType.TIMESTAMP)
    @Column(name = "ngay_bat_dau")
    private Date ngayBatDau;
    
    @Temporal(TemporalType.TIMESTAMP)
    @Column(name = "ngay_ket_thuc")
    private Date ngayKetThuc;
    
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "ma_dia_diem")
    private DiaDiem diaDiem;
}
