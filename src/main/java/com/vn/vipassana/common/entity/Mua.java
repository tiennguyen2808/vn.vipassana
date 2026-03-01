package com.vn.vipassana.common.entity;

import lombok.EqualsAndHashCode;
import lombok.Data;
import lombok.NoArgsConstructor;
import jakarta.persistence.*;


@EqualsAndHashCode(callSuper = false)
@Entity
@Table(name = "Mua")
@NoArgsConstructor
@Data
public class Mua extends BaseEntity {
    private static final long serialVersionUID = 1L;
    
    @Column(name = "ten_mua", nullable = false)
    private String tenMua;
    
    @Column(name = "mo_ta")
    private String moTa;
}
