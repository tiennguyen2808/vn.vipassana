package com.vn.vipassana.common.entity;

import lombok.EqualsAndHashCode;
import lombok.Data;
import lombok.NoArgsConstructor;
import jakarta.persistence.*;

@EqualsAndHashCode(callSuper = false)
@Entity
@Table(name = "NhomNguyenLieu")
@NoArgsConstructor
@Data
public class NhomNguyenLieu extends BaseEntity {
    private static final long serialVersionUID = 1L;
    @Column(name = "ten_nhom_nguyen_lieu", nullable = false)
    private String tenNhomNguyenLieu;
    
    @Column(name = "mo_ta")
    private String moTa;
}
