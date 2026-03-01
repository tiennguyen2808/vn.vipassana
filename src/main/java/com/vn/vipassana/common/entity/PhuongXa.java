package com.vn.vipassana.common.entity;

import lombok.EqualsAndHashCode;
import lombok.Data;
import lombok.NoArgsConstructor;
import jakarta.persistence.*;

@EqualsAndHashCode(callSuper = false)
@Entity
@Table(name = "PhuongXa")
@NoArgsConstructor
@Data
public class PhuongXa extends BaseEntity {
    private static final long serialVersionUID = 1L;
    @Column(name = "ten_phuong_xa", nullable = false)
    private String tenPhuongXa;
    
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "ma_tinh")
    private Tinh tinh;
}
