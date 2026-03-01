package com.vn.vipassana.common.entity;

import lombok.EqualsAndHashCode;
import lombok.Data;
import lombok.NoArgsConstructor;
import jakarta.persistence.*;

@EqualsAndHashCode(callSuper = false)
@Entity
@Table(name = "PhanLoai")
@NoArgsConstructor
@Data
public class PhanLoai extends BaseEntity {
    private static final long serialVersionUID = 1L;
    @Column(name = "ten_phan_loai", nullable = false)
    private String tenPhanLoai;
    
    @Column(name = "mo_ta")
    private String moTa;
}
