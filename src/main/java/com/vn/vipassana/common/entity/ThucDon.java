package com.vn.vipassana.common.entity;

import lombok.EqualsAndHashCode;
import lombok.Data;
import lombok.NoArgsConstructor;
import jakarta.persistence.*;

@EqualsAndHashCode(callSuper = false)
@Entity
@Table(name = "ThucDon")
@NoArgsConstructor
@Data
public class ThucDon extends BaseEntity {
    private static final long serialVersionUID = 1L;
    @Column(name = "ten_thuc_don", nullable = false)
    private String tenThucDon;
    
    @Column(name = "mo_ta")
    private String moTa;
    
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "ma_mua")
    private Mua mua;
}
