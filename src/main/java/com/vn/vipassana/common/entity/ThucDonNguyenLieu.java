package com.vn.vipassana.common.entity;

import lombok.EqualsAndHashCode;
import lombok.Data;
import lombok.NoArgsConstructor;
import jakarta.persistence.*;

@EqualsAndHashCode(callSuper = false)
@Entity
@Table(name = "ThucDon_NguyenLieu")
@NoArgsConstructor
@Data
public class ThucDonNguyenLieu extends BaseEntity {
    private static final long serialVersionUID = 1L;
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "ma_thuc_don", nullable = false)
    private ThucDon thucDon;
    
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "ma_nguyen_lieu", nullable = false)
    private NguyenLieu nguyenLieu;
    
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "ma_huong_dan")
    private HuongDan huongDan;
}
