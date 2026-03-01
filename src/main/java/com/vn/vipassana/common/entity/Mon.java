package com.vn.vipassana.common.entity;

import lombok.EqualsAndHashCode;
import lombok.Data;
import lombok.NoArgsConstructor;
import jakarta.persistence.*;


@EqualsAndHashCode(callSuper = false)
@Entity
@Table(name = "Mon")
@NoArgsConstructor
@Data
public class Mon extends BaseEntity {
    private static final long serialVersionUID = 1L;
    
    @Column(name = "ten_mon", nullable = false)
    private String tenMon;
    
    @Column(name = "mo_ta")
    private String moTa;
    
    @Enumerated(EnumType.STRING)
    @Column(name = "nhom_mon_an")
    private NhomMonAn nhomMonAn;
    
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "ma_buoi")
    private Buoi buoi;
}
