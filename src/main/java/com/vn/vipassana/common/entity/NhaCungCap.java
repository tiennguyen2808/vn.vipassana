package com.vn.vipassana.common.entity;

import lombok.EqualsAndHashCode;
import lombok.Data;
import lombok.NoArgsConstructor;
import jakarta.persistence.*;

@EqualsAndHashCode(callSuper = false)
@Entity
@Table(name = "NhaCungCap")
@NoArgsConstructor
@Data
public class NhaCungCap extends BaseEntity {
    private static final long serialVersionUID = 1L;
    @Column(name = "ten_nha_cung_cap", nullable = false)
    private String tenNhaCungCap;
    
    @Column(name = "sdt")
    private String sdt;
    
    @Column(name = "email")
    private String email;
    
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "ma_dia_chi")
    private DiaChi diaChi;
}
