package com.vn.vipassana.common.entity;

import lombok.EqualsAndHashCode;
import lombok.Data;
import lombok.NoArgsConstructor;
import jakarta.persistence.*;

@EqualsAndHashCode(callSuper = false)
@Entity
@Table(name = "NhaCungCap_NguyenLieu")
@NoArgsConstructor
@Data
public class NhaCungCapNguyenLieu extends BaseEntity {
    private static final long serialVersionUID = 1L;
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "ma_nha_cung_cap", nullable = false)
    private NhaCungCap nhaCungCap;
    
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "ma_nguyen_lieu", nullable = false)
    private NguyenLieu nguyenLieu;
}
