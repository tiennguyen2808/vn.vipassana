package com.vn.vipassana.common.entity;

import lombok.EqualsAndHashCode;
import lombok.Data;
import lombok.NoArgsConstructor;
import jakarta.persistence.*;

@EqualsAndHashCode(callSuper = false)
@Entity
@Table(name = "DiaDiem")
@NoArgsConstructor
@Data
public class DiaDiem extends BaseEntity {
    private static final long serialVersionUID = 1L;
    @Column(name = "ten_dia_diem", nullable = false)
    private String tenDiaDiem;
    
    @Column(name = "mo_ta")
    private String moTa;
}
